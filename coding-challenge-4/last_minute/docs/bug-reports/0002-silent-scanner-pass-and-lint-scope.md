# Bug report 0002: silent zero-target vulnerability scans and flat `clj-kondo` shadowing

## Symptom and impact

Running `trivy fs --scanners vuln .` or `trivy fs --format cyclonedx .` on `coding-challenge-4/last_minute/` exits `0` while scanning zero files (`Number of language-specific files num=0`, `0` Software Bill of Materials components). Running `osv-scanner` on `deps.edn` or a directory of raw JARs likewise skips Clojure dependencies completely. At the same time, running `clj-kondo --lint src test test-ext scripts dev/spikes` in one flat pass reports 42 false errors because archived spike files shadow production namespaces. For example, `dev/spikes/http-stack-comparison/.../ext/http_ring.clj` defines a 4-argument `swap-command!` that shadows `src/.../ext/http_ring.clj`'s 5-argument version.

## Root cause and why green tests missed it

Neither `trivy fs` nor `osv-scanner` parses Clojure `deps.edn` natively. Without an explicit assertion that scanned targets exceed zero, a scanner invocation reports a silent green pass. Existing Babashka checks (`bb check:all`, `bb check:engine`) covered docs, purity, and unit tests. They did not check closed-pipe `EPIPE` error propagation on the built uberjar, isolated `TMPDIR` smoke execution, or resolved-JAR vulnerability scanning.

## Minimal reproduction (on commit `b508f39`)

Run `trivy fs --scanners vuln --format table coding-challenge-4/last_minute` and inspect the scanner summary:

```text
INFO [report] Supported files for scanner(s) not found. scanners=[vuln]
Number of language-specific files num=0
```

## Fix and residual trade-off (commit `e4b3aa2`)

1. Add `scripts/check_runtime_and_supply_chain.py` and wire `bb check:security` in `bb.edn`.
2. Resolve the real classpath JARs via `clojure -Spath` and scan them with `trivy rootfs`, failing closed when `trivy` is missing or scans zero targets.
3. Verify closed-pipe `EPIPE` non-zero exit (with an I/O error on stderr) against `target/last-minute-engine.jar` and run `test_e6_diff.py` from a clean working directory with `TMPDIR` unset.
4. Keep production `clj-kondo` linting scoped to `src`, `test`, `test-ext`, and `scripts` (0 errors, 0 warnings) rather than mixing throwaway `dev/spikes/` namespaces into the same pass.

Residual note: `dev/spikes/http-load-and-replicas/generators/pom.xml` (an offline load-generator spike, not shipped in the submission uberjar) still carries 63 transitive advisories in Netty, Jackson, and Logback. Keep spike Maven descriptors isolated from production classpaths.
