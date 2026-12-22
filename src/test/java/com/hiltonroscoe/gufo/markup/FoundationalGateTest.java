package com.hiltonroscoe.gufo.markup;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Phase 1. The executable questions are the CqSpec records below.
 * The catalog is cq/foundational-cq.ttl.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void spinePassesTheGlobalGate() throws Exception {
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", files));

        var catalog = Files.readString(ROOT.resolve("cq/foundational-cq.ttl"), StandardCharsets.UTF_8);
        var cqs = List.of(
                new CqSpec("publication-object", """
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
                        ASK WHERE { markup:NormativePublication rdfs:subClassOf gufo:Object }
                        """, 1),
                new CqSpec("iso-object", """
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        ASK WHERE { markup:iso8879 a gufo:Object }
                        """, 1),
                new CqSpec("language-abstract", """
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
                        ASK WHERE { markup:FormalLanguage rdfs:subClassOf gufo:AbstractIndividual }
                        """, 1),
                CqSpec.inconsistency("language-not-object", """
                        @prefix gufo: <http://purl.org/nemo/gufo#> .
                        @prefix markup: <https://hiltonroscoe.com/ns/gufo/markup#> .
                        markup:sgmlFormalLanguage a gufo:Object .
                        """),
                new CqSpec("defines", """
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        ASK WHERE { markup:iso8879 markup:defines markup:sgmlFormalLanguage }
                        """, 1),
                new CqSpec("violation", """
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        ASK WHERE {
                            markup:sampleViolation a gufo:Situation .
                            markup:sampleViolation markup:violates markup:sampleConstraint .
                        }
                        """, 1),
                new CqSpec("event-violation", """
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        ASK WHERE {
                            markup:sampleEventViolation a markup:Violation ;
                                markup:violationSubject markup:sampleEvent .
                            markup:sampleEvent a gufo:Event .
                        }
                        """, 1),
                new CqSpec("aligns-with-types", """
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
                        ASK WHERE {
                            markup:alignsWith rdfs:domain gufo:Type ;
                                rdfs:range gufo:Type .
                        }
                        """, 1),
                new CqSpec("aligns-with-endpoints-typed", """
                        PREFIX gufo: <http://purl.org/nemo/gufo#>
                        PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                        ASK WHERE {
                            markup:sampleAlignedClass markup:alignsWith <https://example.org/ns/other#SampleAlignedTarget> .
                            markup:sampleAlignedClass a gufo:Type .
                            <https://example.org/ns/other#SampleAlignedTarget> a gufo:Type .
                        }
                        """, 1));
        assertTrue(catalog.contains("markup:NormativePublication rdfs:subClassOf gufo:Object"));
        assertTrue(catalog.contains("markup:sgmlFormalLanguage a gufo:Object"));

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, "P1");
        var gate = Gate.withGufo(NS, files, Bundled.gufoOntology(), List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }
}
