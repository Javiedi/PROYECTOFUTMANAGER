package PROYECTOFUTMANAGER.Controlador;

import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;
import org.junit.platform.launcher.listeners.TestExecutionSummary;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

// CORS gestionado globalmente en Config/WebConfig.java
@RestController
@RequestMapping("/api/tests")
public class TestController {

    /**
     * GET /api/tests/run
     *
     * Lanza el runner de JUnit 5 en tiempo de ejecución y devuelve un resumen
     * con las claves exactas que espera el componente TestWidget.jsx del frontend:
     *
     * {
     *   "status":        "PASSED" | "FAILED",
     *   "succeeded":     <int>,
     *   "failed":        <int>,
     *   "totalExecuted": <int>
     * }
     */
    @GetMapping("/run")
    public ResponseEntity<Map<String, Object>> ejecutarTestsDesdeFront() {
        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(DiscoverySelectors.selectPackage("PROYECTOFUTMANAGER"))
                .build();

        Launcher launcher = LauncherFactory.create();
        SummaryGeneratingListener listener = new SummaryGeneratingListener();

        launcher.registerTestExecutionListeners(listener);
        launcher.execute(request);

        TestExecutionSummary summary = listener.getSummary();

        // LinkedHashMap para garantizar el orden de las claves en el JSON
        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("status", summary.getTestsFailedCount() == 0 ? "PASSED" : "FAILED");
        respuesta.put("succeeded", (int) summary.getTestsSucceededCount());
        respuesta.put("failed", (int) summary.getTestsFailedCount());
        respuesta.put("totalExecuted", (int) summary.getTestsStartedCount());

        return ResponseEntity.ok(respuesta);
    }
}