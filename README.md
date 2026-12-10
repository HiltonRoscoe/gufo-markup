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

## Event-B

This middle ontology stays in OWL. `references/` holds no pinned edition, and [docs/clause-map.md](docs/clause-map.md) records that the leaves are the shared classes of this model. The closure of `https://hiltonroscoe.com/ns/gufo/markup#` is that document and gUFO. `https://hiltonroscoe.com/ns/gufo/markup#requirement-levels` imports those two. Every leaf classifies individuals that are present together. Element, attribute, document, and parse stay in the specification ontologies that import this one. The OWL modules are the whole formalization.

| Clause | Reading |
|---|---|
| 1 | `markup:NormativePublication` is a kind of `gufo:Object`. |
| 2–5 | International standard, recommendation, technical corrigendum, and erratum are disjoint subkinds. `markup:amends` relates a corrigendum or an erratum to the publication it corrects. Both publications are present together. |
| 6–7 | Referenced publication and host specification are roles of that kind. |
| 8–9 | `markup:FormalLanguage` is an abstract individual. `markup:defines` links the publication to that rule-set. The publication and the language stay distinct individuals. |
| 10 | `markup:Constraint` is the same rule for every subject. The failure of that rule is the situation on clause 11. |
| 11 | `markup:Violation` is a situation type. `markup:violates` and `markup:violationSubject` are the links that constitute that situation. |
| 12 | `markup:IetfRfc` is a further disjoint subkind of normative publication. |
| 13 | `markup:RequirementLevel` is the closed enumeration of the five BCP 14 levels. |
| 14 | `markup:hasRequirementLevel` is a functional link from a constraint to one of those levels. |
| 15 | `markup:Bcp14CaseRule` is a constraint: a BCP 14 key word carries its defined level when it is written in uppercase. |

`markup:alignsWith` has no coverage leaf. It relates a class to a class in another ontology, and an alignment is a link between co-existing classes.

## CI

GitHub Actions runs the same gate on every pull request and push to `main` (`gate / gate` is the required check). Local: `.\ci\gate.ps1` — identical to what CI runs. `ci\upstream.lock` pins this repository's upstreams; `ci\sync-deps.ps1` syncs local siblings to the pins.
