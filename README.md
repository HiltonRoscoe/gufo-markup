# gUFO-Markup

Shared middle ontology for published norms and the formal languages they define. Namespace `https://hiltonroscoe.com/ns/gufo/markup#`. Turtle prefix `markup`.

Specification ontologies import this IRI. 

The family readings for these classes are in [../gufo-harness/docs/gufo-use-rules.md](../gufo-harness/docs/gufo-use-rules.md).

The gate is `com.hiltonroscoe.gufo:gufo-harness`. 

```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, competency questions, and a coverage entry for every leaf. A phase passes only when all of them pass.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.


```
references/                    pinned edition (PDF files are gitignored)
ontology/smoke-test.ttl        Phase 0, loaded alone
ontology/foundational.ttl      Phase 1 spine
ontology/foundational-abox.ttl Phase 1 examples, including one negative probe
ontology/clauses.ttl           leaf manifest
ontology/coverage.ttl          one Coverage- entry per leaf
cq/                            competency-question catalogs
docs/clause-map.md             clause to phase map, written before further classes
tests are under src/test/java
skills/ontology-inconsistency-triage/
ci/gate.ps1
```

Write the clause map before adding a class. For each construct that also exists in another ontology, record import, subclass, alignment, citation, or a shared third ontology in the module comment before the axiom. Modules of this specification import one another. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.

## CI

GitHub Actions runs the same gate on every pull request and push to `main` (`gate / gate` is the required check). Local: `.\ci\gate.ps1` — identical to what CI runs. `ci\upstream.lock` pins this repository's upstreams; `ci\sync-deps.ps1` syncs local siblings to the pins.
