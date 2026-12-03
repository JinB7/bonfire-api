package io.github.jinb7.gamecuration.domain.curation.dto;

public record CurationListItemResponse(
        int appId,
        String name,
        String comment,
        String headerImageUrl,
        String shortDescription
) {
}
