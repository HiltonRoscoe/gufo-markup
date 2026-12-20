package com.hiltonroscoe.gufo.markup;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Phase 2 (BCP 14 / RFC 2119 / RFC 8174 requirement levels) and global coverage gate.
 */
class RequirementLevelsGateTest {

    private static final String BASE_NS = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String MOD_IRI = "https://hiltonroscoe.com/ns/gufo/markup#requirement-levels";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void requirementLevelsPassPhaseAndGlobalGate() throws Exception {
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/requirement-levels.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"),
                ROOT.resolve("ontology/requirement-levels-abox.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(BASE_NS + "specQuote", files));

        var catalog = Files.readString(ROOT.resolve("cq/requirement-levels-cq.ttl"), StandardCharsets.UTF_8);
        var cqs = List.of(
                new CqSpec("rfc-is-publication", """
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        ASK WHERE {
                            markup:rfc2119 a markup:NormativePublication .
                            markup:rfc2119 a gufo:Object .
                        }
                        """, 1),
                new CqSpec("requirement-level-abstract", """
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        ASK WHERE { markup:mustLevel a gufo:AbstractIndividual }
                        """, 1),
                CqSpec.inconsistency("requirement-level-not-object", """
                        @prefix gufo: <http://purl.org/nemo/gufo#> .
                        @prefix markup: <https://hiltonroscoe.com/ns/gufo/markup#> .
                        markup:mustLevel a gufo:Object .
                        """),
                new CqSpec("constraint-has-level", """
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        ASK WHERE { markup:sampleMustConstraint markup:hasRequirementLevel markup:mustLevel }
                        """, 1),
                new CqSpec("case-rule-is-constraint", """
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        ASK WHERE { markup:rfc8174UppercaseRule a markup:Constraint }
                        """, 1),
                new CqSpec("rfc-amends-rfc", """
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        ASK WHERE { markup:rfc8174 markup:amends markup:rfc2119 }
                        """, 1));
        assertTrue(catalog.contains("markup:rfc2119 a markup:NormativePublication"));
        assertTrue(catalog.contains("markup:mustLevel a gufo:Object"));

        var supports = List.of(
                new SupportOntology("http://purl.org/nemo/gufo#", Bundled.gufoOntology()),
                new SupportOntology(MOD_IRI, ROOT.resolve("ontology/requirement-levels.ttl")));
        var globalCoverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null);
        var gate = new Gate(BASE_NS, files, supports, List.of(Bundled.gufoShapes()), cqs, globalCoverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }
}
