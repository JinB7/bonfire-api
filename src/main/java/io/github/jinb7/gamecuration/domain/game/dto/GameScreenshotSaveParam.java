package io.github.jinb7.gamecuration.domain.game.dto;

public record GameScreenshotSaveParam(
        int appId,
        int ordinal,
        String imageUrl
) {
}
