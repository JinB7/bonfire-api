package io.github.jinb7.gamecuration.domain.game.dto;

import java.util.List;

public record GameDetailBundle(
        GameDetailSaveParam detail,
        List<GameScreenshotSaveParam> screenshots,
        List<GameSteamTagSaveParam> tags
) {
    public static GameDetailBundle empty(int appId) {
        return new GameDetailBundle(
                new GameDetailSaveParam(appId, null, null),
                List.of(),
                List.of());
    }
}