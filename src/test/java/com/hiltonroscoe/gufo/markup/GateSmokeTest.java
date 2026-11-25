package com.hiltonroscoe.gufo.markup;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Phase 0. The smoke module is loaded alone. */
class GateSmokeTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void smokeTestModulePassesGate() throws Exception {
        var cqs = List.of(new CqSpec("kind-of-object", """
                PREFIX gufo: <http://purl.org/nemo/gufo#>
                PREFIX markup: <https://hiltonroscoe.com/ns/gufo/markup#>
                PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
                ASK WHERE { markup:NormativePublication rdfs:subClassOf gufo:Object }
                """, 1));
        var gate = Gate.withGufo(NS, List.of(ROOT.resolve("ontology/smoke-test.ttl")),
                Bundled.gufoOntology(), List.of(Bundled.gufoShapes()), cqs, null);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }
}
