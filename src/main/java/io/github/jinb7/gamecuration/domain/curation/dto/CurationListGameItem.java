package io.github.jinb7.gamecuration.domain.curation.dto;

public record CurationListGameItem(
        Integer listId,
        Integer appId,
        String comment,
        Integer sortOrder
) {
}
