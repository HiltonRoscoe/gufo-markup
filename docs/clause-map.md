# Clause map

This repository is the shared markup middle model, not a specification edition. The leaves are the shared classes. Specification ontologies import `https://hiltonroscoe.com/ns/gufo/markup#` and do not copy these classes.

| Leaf | Class | Phase |
|---|---|---|
| 1 | `markup:NormativePublication` | P1 |
| 2 | `markup:InternationalStandard` | P1 |
| 3 | `markup:Recommendation` | P1 |
| 4 | `markup:TechnicalCorrigendum` | P1 |
| 5 | `markup:Erratum` | P1 |
| 6 | `markup:ReferencedPublication` | P1 |
| 7 | `markup:HostSpecification` | P1 |
| 8 | `markup:FormalLanguage` | P1 |
| 9 | `markup:defines` | P1 |
| 10 | `markup:Constraint` | P1 |
| 11 | `markup:Violation` | P1 |
| 12 | `markup:IetfRfc` | P2 |
| 13 | `markup:RequirementLevel` | P2 |
| 14 | `markup:hasRequirementLevel` | P2 |
| 15 | `markup:Bcp14CaseRule` | P2 |

Element, attribute, document, and parse stay in the specification ontologies. Phase 2 (`ontology/requirement-levels.ttl`) models BCP 14 (RFC 2119 and RFC 8174) requirement levels without modifying `ontology/foundational.ttl`.
