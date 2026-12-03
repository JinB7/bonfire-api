package io.github.jinb7.gamecuration.domain.game.model;

public record GameSteamTag (
        int appId,
        int tagId,
        int weight
) {}
