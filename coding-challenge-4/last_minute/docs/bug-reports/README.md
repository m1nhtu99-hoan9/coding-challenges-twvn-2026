# Bug reports

This folder records standalone, reproducible defect reports discovered during security and operational hardening of `last_minute`, along with the commit that resolved each issue.

| Report | Summary | Repro baseline | Fixed in |
| --- | --- | --- | --- |
| [0001-protobuf-java-cve-and-pre22-gencode.md](0001-protobuf-java-cve-and-pre22-gencode.md) | Four `HIGH` advisories in `protobuf-java 3.12.2` and hidden `warnPre22Gencode` runtime crash after upgrading to `3.25.6` | `b508f39` | `e4b3aa2` |
| [0002-silent-scanner-pass-and-lint-scope.md](0002-silent-scanner-pass-and-lint-scope.md) | Silent zero-target passes from `trivy fs` and `osv-scanner` on `deps.edn`, plus spike namespace shadowing in flat `clj-kondo` runs | `b508f39` | `e4b3aa2` |
