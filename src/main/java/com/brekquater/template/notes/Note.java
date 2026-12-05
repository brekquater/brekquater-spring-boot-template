// SPDX-License-Identifier: Apache-2.0
// Copyright Brekquater

package com.brekquater.template.notes;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * A note, as the API returns it.
 *
 * @param id the note's number
 * @param title a short heading
 * @param content the text of the note
 */
public record Note(
        @Schema(example = "1") long id,
        @Schema(example = "Groceries") String title,
        @Schema(example = "Milk and bread") String content) {}
