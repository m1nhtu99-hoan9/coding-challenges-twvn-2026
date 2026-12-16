;; Scene 1: 1,000,000-order stream, merger day, and duplicate replay.
;; Aliases:      -A:test (or -A:test:ext-http:ext-routing)
;; Working dir:  coding-challenge-4/last_minute
;; How to run:   In Cursive, Load File in REPL (or switch to demo.one-million), then
;;               evaluate each form inside (comment ...) one at a time. The comment
;;               block itself evaluates to nil.
;; Run time:     under 2 seconds for a 10,000-row streaming sample
;; Outputs:      recorded against source baseline a283444, committed in bf8b2bd

(ns demo.one-million
  (:require [clojure.java.io :as io]
            [jsonista.core :as json]
            [last-minute.coding-challenge-4.core.dispatch :as dispatch]
            [last-minute.coding-challenge-4.core.normalize :as norm]
            [last-minute.coding-challenge-4.shell.data :as sdata])
  (:import [java.util.zip GZIPInputStream]))

(comment
  ;; 1. RECALL: brief rules and streaming contract.
  ;; Acceptance Criterion 8 (duplicate replay, ../README.md:211):
  ;;   "When an order_id was already seen in this run, quoted or rejected, print its
  ;;    first output line again with duplicate: true, even if the rest of the order is
  ;;    different. A duplicate takes no capacity."
  ;; Acceptance Criterion 9 (throughput, ../README.md:212):
  ;;   "On the 11.11 sale day the shops send 1,000,000 orders.
  ;;    ./run.sh load/data < load/orders-1m.jsonl must finish in under 60 seconds."
  ;; Acceptance Criteria 6 & 7 (merger day, ../README.md:103,114-115):
  ;;   "The merger date is the effective_from of mapping.csv."
  ;;   "Old orders keep their price." / "Old addresses still work."
  {:fn       'dispatch/dispatch-order!
   :args     '[rules state parsed-order]
   :output   '{:order_id str :status "quoted|rejected" :lane str :chargeable_g int
               :base int :surcharge int :total int :distance_km int-or-nil
               :pickup_date "YYYY-MM-DD" :promised_date "YYYY-MM-DD"
               :duplicate bool :reason str-or-nil}
   :glossary {:chargeable-weight "max(actual weight_g, ceil(L*W*H / 5))"
              :pickup-slip       "when a hub is full on order day, pickup moves to the next day with room"
              :duplicate         "a repeated order_id in the same run; replays first output, books 0 g"}}
  ;; => (baseline a283444, committed in bf8b2bd) {:fn dispatch/dispatch-order!, :args [rules state parsed-order], :output {...}, :glossary {...}}

  ;; 2. LOOK AT THE DATA: stream the first 10,000 rows from ../load/orders-1m.jsonl.gz with clojure.core.
  ;; Scope: all numbers below describe the first 10,000 rows only (not all 1,000,000).
  ;; Note: every sampled row is dated 2025-11-11 (after both transitions), so this file cannot show a pre-merger slip.
  ;; Quality finding: 49 rows in the 10,000-row sample have weight_g = 0 (triggers BAD_WEIGHT).
  (with-open [gz (GZIPInputStream. (io/input-stream "../load/orders-1m.jsonl.gz"))
              r  (io/reader gz)]
    (let [rows (into [] (comp (take 10000) (map json/read-value)) (line-seq r))
          ws   (sort (map #(get % "weight_g") rows))
          ids  (map #(get % "order_id") rows)]
      {:sample-rows    (count rows)
       :unique-ids     (count (set ids))
       :duplicates     (- (count rows) (count (set ids)))
       :dates          (frequencies (map #(get % "created_at") rows))
       :weight-g-stats {:min (first ws) :median (nth ws 5000) :max (last ws)}
       :with-dims      (count (filter #(contains? % "length_cm") rows))
       :zero-weight    (count (filter #(zero? (get % "weight_g" -1)) rows))}))
  ;; => (baseline a283444, committed in bf8b2bd) {:sample-rows 10000, :unique-ids 9580, :duplicates 420, :dates {"2025-11-11" 10000}, :weight-g-stats {:min 0, :median 2505, :max 5000}, :with-dims 1981, :zero-weight 49}

  ;; Inspect 3 sample rows from the start of ../load/orders-1m.jsonl.gz.
  (with-open [gz (GZIPInputStream. (io/input-stream "../load/orders-1m.jsonl.gz"))
              r  (io/reader gz)]
    (into [] (comp (take 3) (map json/read-value)) (line-seq r)))
  ;; => (baseline a283444, committed in bf8b2bd) [{"order_id" "sale-0000001", "created_at" "2025-11-11", "weight_g" 1882, "from" {"ward" "Tân Phú", "district" "Đồng Xoài", "province" "Bình Phước"}, "to" {"ward" "Hàng Đào", "district" "Hoàn Kiếm", "province" "Hà Nội"}, "length_cm" 37, "width_cm" 10, "height_cm" 7} ...]

  ;; Quality check on the 10,000-row sample: do any repeated order_ids change their payload?
  (with-open [gz (GZIPInputStream. (io/input-stream "../load/orders-1m.jsonl.gz"))
              r  (io/reader gz)]
    (let [rows  (into [] (comp (take 10000) (map json/read-value)) (line-seq r))
          dups  (filter #(> (count (val %)) 1) (group-by #(get % "order_id") rows))]
      {:sample-rows         10000
       :duplicate-id-groups (count dups)
       :changed-payloads    (count (filter #(> (count (set (val %))) 1) dups))
       :example-dup-id      (key (first dups))}))
  ;; => (baseline a283444, committed in bf8b2bd) {:sample-rows 10000, :duplicate-id-groups 405, :changed-payloads 0, :example-dup-id "sale-0005539"}

  ;; Same data outside the JVM with Babashka (run from last_minute/):
  ;;   mise exec -- bb -e '(with-open [r (clojure.java.io/reader (java.util.zip.GZIPInputStream. (clojure.java.io/input-stream "../load/orders-1m.jsonl.gz")))] (let [rows (into [] (comp (take 10000) (map #(cheshire.core/parse-string % true))) (line-seq r))] {:rows (count rows) :dups (- (count rows) (count (set (map :order_id rows)))) :dates (frequencies (map :created_at rows))}))'
  ;; => (baseline a283444, committed in bf8b2bd) {:rows 10000, :dups 420, :dates {"2025-11-11" 10000}}

  ;; 3. PICK ONE ROW: quote row 1 from ../load/orders-1m.jsonl.gz against ../load/data.
  ;; same data, same REPL, now the production function
  ;; Why: row 1 is a real 2025-11-11 sale order (post-merger and post-distance-rule).
  ;; Prediction: returns status "quoted", duplicate false, non-nil distance_km, pickup_date "2025-11-11".
  (let [rules  (sdata/load-rules "../load/data")
        state  (dispatch/make-stream-state rules)
        mapper (json/object-mapper {:decode-key-fn true})
        raw    (with-open [gz (GZIPInputStream. (io/input-stream "../load/orders-1m.jsonl.gz"))
                           r  (io/reader gz)]
                 (json/read-value (first (line-seq r)) mapper))]
    (dispatch/dispatch-order! rules state (norm/parse-order raw)))
  ;; => (baseline a283444, committed in bf8b2bd) {:duplicate false, :chargeable_g 1882, :lane "CROSS_REGION", :pickup_date "2025-11-11", :reason nil, :total 53000, :order_id "sale-0000001", :status "quoted", :promised_date "2025-11-17", :distance_km 1515, :base 50000, :surcharge 3000}

  ;; 4. CHANGE ONE THING: resend row 1 with 10x weight (changed payload) and verify full replay equality.
  ;; Prediction: retry equals (assoc first-q :duplicate true) across every field.
  (let [rules   (sdata/load-rules "../load/data")
        state   (dispatch/make-stream-state rules)
        mapper  (json/object-mapper {:decode-key-fn true})
        raw     (with-open [gz (GZIPInputStream. (io/input-stream "../load/orders-1m.jsonl.gz"))
                            r  (io/reader gz)]
                  (json/read-value (first (line-seq r)) mapper))
        first-q (dispatch/dispatch-order! rules state (norm/parse-order raw))
        retry-q (dispatch/dispatch-order! rules state
                                          (norm/parse-order (update raw :weight_g * 10)))]
    {:exact-replay? (= retry-q (assoc first-q :duplicate true))
     :duplicate     [(:duplicate first-q) (:duplicate retry-q)]})
  ;; => (baseline a283444, committed in bf8b2bd) {:exact-replay? true, :duplicate [false true]}

  ;; Optional check on ../data (20 kg Bình Dương hub on 2025-06-30) through the production writer:
  ;; Proves a duplicate takes 0 g (all 3 stay on 2025-06-30), while a distinct 15 kg order C slips across merger day to 2025-07-01.
  (let [rules (sdata/load-rules "../data")
        base  {:created_at "2025-06-30"
               :from {:ward "Phú Cường" :district "Thủ Dầu Một" :province "Bình Dương"}
               :to   {:ward "Phú Cường" :district "Thủ Dầu Một" :province "Bình Dương"}}
        run   (fn [orders]
                (let [state (dispatch/make-stream-state rules)]
                  (mapv #(:pickup_date (dispatch/dispatch-order! rules state (norm/parse-order %))) orders)))]
    {:with-duplicate (run [(assoc base :order_id "A" :weight_g 15000)
                           (assoc base :order_id "A" :weight_g 15000)
                           (assoc base :order_id "B" :weight_g 5000)])
     :with-new-id    (run [(assoc base :order_id "A" :weight_g 15000)
                           (assoc base :order_id "C" :weight_g 15000)
                           (assoc base :order_id "B" :weight_g 5000)])})
  ;; => (baseline a283444, committed in bf8b2bd) {:with-duplicate ["2025-06-30" "2025-06-30" "2025-06-30"], :with-new-id ["2025-06-30" "2025-07-01" "2025-06-30"]}

  ;; 5. NOT SHOWN: full 1,000,000-order wall-clock timing (run ./run.sh in terminal) and the unbuilt 20,000,000-order multi-machine design.
  )
