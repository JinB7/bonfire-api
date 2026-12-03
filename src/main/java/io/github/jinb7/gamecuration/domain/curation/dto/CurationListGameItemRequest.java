package io.github.jinb7.gamecuration.domain.curation.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CurationListGameItemRequest(
        @NotNull
        @Positive
        Integer appId,

        @Size(max = 100)
        String comment,

        @NotNull
        @Positive
        Integer sortOrder
) {
    public CurationListGameItemRequest {
        if (comment != null && comment.isBlank()) {
            comment = null;
        }
    }
}