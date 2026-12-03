package io.github.jinb7.gamecuration.domain.curation.model;

public record CurationListItem(
        Integer listId,
        Integer appId,
        String comment,
        Integer sortOrder
) {
}
