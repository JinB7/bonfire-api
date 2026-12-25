package io.github.jinb7.gamecuration.domain.curation.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CurationListUpdateRequest(
        @NotBlank
        @Size(max = 50)
        String title,

        @Size(max = 200)
        String intro,

        @NotEmpty
        List<@NotNull @Positive Integer> tagIds,

        @NotEmpty
        List<@NotNull @Valid CurationListGameItemRequest> games
) {
    public CurationListUpdateRequest {
        if (intro != null && intro.isBlank()) {
            intro = null;
        }
    }
}
