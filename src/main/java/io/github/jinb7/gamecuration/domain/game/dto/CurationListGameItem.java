package io.github.jinb7.gamecuration.domain.game.dto;

public record CurationListGameItem(
        Integer listId,
        Integer appId,
        String comment,
        Integer sortOrder
) {
}
