package com.example.api.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.restassured.response.Response;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Global Cucumber hooks for capturing evidence after each scenario.
 */
public class Hooks {

    // We'll inject the last response from steps
    public static Response lastResponse;

    @After
    public void saveEvidence(Scenario scenario) throws IOException {
        if (lastResponse != null) {
            // Create a folder per scenario under target/evidence
            Path evidenceDir = Path.of("target", "evidence",
                    scenario.getName().replaceAll("\\s+", "_"));
            Files.createDirectories(evidenceDir);

            // Save response body
            try (FileWriter res = new FileWriter(evidenceDir.resolve("response.json").toFile())) {
                res.write(lastResponse.asPrettyString());
            }

            // Save metadata
            try (FileWriter meta = new FileWriter(evidenceDir.resolve("metadata.txt").toFile())) {
                meta.write("Status Code: " + lastResponse.getStatusCode() + "\n");
                meta.write("Headers: " + lastResponse.getHeaders() + "\n");
                meta.write("Time (ms): " + lastResponse.getTime() + "\n");
            }

            // Tag evidence in Cucumber report
            scenario.log("Evidence saved to: " + evidenceDir.toAbsolutePath());
        }
    }
}