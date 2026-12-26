// SPDX-License-Identifier: Apache-2.0
// Copyright Brekquater

package com.brekquater.template.api;

import io.swagger.v3.core.converter.ModelConverters;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.http.ProblemDetail;
import org.springframework.stereotype.Component;

/**
 * Documents the body of every error response, which {@link ApiErrors} makes a problem detail. A controller then states
 * only an error's code and meaning: {@code @ApiResponse(responseCode = "404", description = "The note does not exist")}.
 */
@Component
class ProblemResponses implements OpenApiCustomizer {

    private static final String PROBLEM_JSON = org.springframework.http.MediaType.APPLICATION_PROBLEM_JSON_VALUE;
    private static final String PROBLEM_SCHEMA = "#/components/schemas/ProblemDetail";

    @Override
    public void customise(OpenAPI document) {
        if (document.getComponents() == null) {
            document.setComponents(new Components());
        }
        ModelConverters.getInstance(true).readAll(ProblemDetail.class).forEach(document.getComponents()::addSchemas);
        if (document.getPaths() != null) {
            document.getPaths().values().forEach(path -> path.readOperations().forEach(ProblemResponses::describeErrors));
        }
    }

    private static void describeErrors(Operation operation) {
        operation.getResponses().forEach((code, response) -> {
            if (isError(code)) {
                response.setContent(problem());
            }
        });
    }

    private static boolean isError(String code) {
        return code.startsWith("4") || code.startsWith("5") || code.equals("default");
    }

    private static Content problem() {
        return new Content().addMediaType(PROBLEM_JSON, new MediaType().schema(new Schema<>().$ref(PROBLEM_SCHEMA)));
    }
}
