package io.github.jinb7.gamecuration.domain.game.model;

import java.util.List;

public record GameDetailBundle(
        GameDetail detail,
        List<GameScreenshot> screenshots,
        List<GameSteamTag> tags
) {
    public static GameDetailBundle empty(int appId) {
        return new GameDetailBundle(
                new GameDetail(appId, null, null),
                List.of(),
                List.of());
    }
}