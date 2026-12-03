package io.github.jinb7.gamecuration.domain.game.model;

public record GameScreenshot(
        int appId,
        int ordinal,
        String imageUrl
) {
}
