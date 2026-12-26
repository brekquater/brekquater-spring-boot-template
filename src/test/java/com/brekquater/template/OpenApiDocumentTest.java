// SPDX-License-Identifier: Apache-2.0
// Copyright Brekquater

package com.brekquater.template;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;

/**
 * Saves the OpenAPI document. The Brekquater Maven plugin checks the API's design on it later in the same build, so
 * {@code ./mvnw verify} gives the same verdict on your machine and in CI.
 */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class OpenApiDocumentTest {

    @LocalServerPort
    private int port;

    @Test
    void savesTheDocumentThatTheBuildChecks() throws IOException {
        HttpResponse<String> response = new TemplateHttpClient(port).get("/v3/api-docs");

        assertThat(response.statusCode()).isEqualTo(200);
        Files.writeString(Path.of("target", "openapi.json"), response.body());
    }
}
