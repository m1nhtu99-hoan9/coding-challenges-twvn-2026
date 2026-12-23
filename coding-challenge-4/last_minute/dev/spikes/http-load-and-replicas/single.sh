#!/usr/bin/env bash
# Single-server step loads: for each read mix R, a fresh server JVM, a 15 s warmup on its
# own day, then 20 s steps of rising HTTP request rates, each step on a new day so every
# step starts with empty capacity. One JSON line per step goes to $OUT/results.jsonl.
# Usage (from last_minute/): INPUTS=<prepare.clj out-dir> OUT=<dir> bash dev/spikes/http-load-and-replicas/single.sh
set -euo pipefail
source dev/spikes/http-load-and-replicas/lib.sh
: "${INPUTS:?prepare.clj output directory}" "${OUT:?output directory}"
MIXES=${MIXES:-"1 10 100"}
STEPS=${STEPS:-"1000 4000 8000 16000 24000 32000 48000 64000"}
PORT=19301
BASE="http://127.0.0.1:$PORT"
DEFAULT_DURATION_S=$(mise exec -- bb -e "
(let [raw (first *command-line-args*)
      parts (re-seq #\"(\d+(?:\.\d+)?)(ms|s|m|h)\" raw)]
  (when (or (empty? parts) (not= raw (apply str (map first parts))))
    (binding [*out* *err*] (println (str \"Unsupported DURATION format: \" raw)))
    (System/exit 2))
  (let [secs (reduce (fn [acc [_ n u]]
                       (let [v (Double/parseDouble n)]
                         (+ acc (case u \"ms\" (/ v 1000.0) \"s\" v \"m\" (* v 60.0) \"h\" (* v 3600.0)))))
                     0.0 parts)
        whole (long (Math/floor secs))]
    (when (< whole 1)
      (binding [*out* *err*] (println (str \"DURATION must be at least 1s: \" raw)))
      (System/exit 2))
    (println whole)))
" -- "${DURATION:-20s}")
MAX_HOLDS_PER_DAY=$(mise exec -- bb -e "
(require '[cheshire.core :as j])
(let [hubs (filter #(and (pos? (or (:count %) 0)) (:capacity_g %)) (:hubs (j/parse-string (slurp (first *command-line-args*)) true)))
      total (double (reduce + (map :count hubs)))
      ;; Keep 20% headroom on the tightest hub so no step exhausts capacity and mixes 409 rejections.
      cap (apply min (map (fn [h] (long (Math/floor (/ (* 0.8 (:capacity_g h)) (/ (:count h) total))))) hubs))]
  (println cap))
" -- "$INPUTS/hubs.json")
mkdir -p "$OUT"
trap stop_servers EXIT
for r in $MIXES; do
  start_server "$PORT" "$OUT/server-r$r.log"
  wait_health "$BASE"
  DURATION=15s step '{"phase":"warmup"}' "$BASE" 200 "$r" 2025-10-01 "$OUT/warmup-r$r.json" /dev/null "$BASE"
  i=0
  for rps in $STEPS; do
    i=$((i + 1))
    orders=$(( rps / (r + 2) )); (( orders > 0 )) || orders=1
    step_s=$(( MAX_HOLDS_PER_DAY / orders ))
    (( step_s > DEFAULT_DURATION_S )) && step_s=$DEFAULT_DURATION_S
    (( step_s < 1 )) && step_s=1
    day=$(date -j -v+"${i}"d -f %Y-%m-%d 2025-11-10 +%Y-%m-%d 2>/dev/null || date -d "2025-11-10 + $i day" +%Y-%m-%d)
    label=$(printf '{"phase":"single","gc":"%s","reads_per_hold":%d,"target_rps":%d,"orders":%d,"duration_s":%d,"day":"%s"}' \
      "${GC_LABEL:-G1}" "$r" "$rps" "$orders" "$step_s" "$day")
    pid=$(port_pid "$PORT")
    DURATION="${step_s}s" step "$label" "$BASE" "$orders" "$r" "$day" "$OUT/r$r-$rps.json" "$OUT/results.jsonl" "$BASE"
  done
  stop_servers
done
