package io.github.jinb7.gamecuration.domain.game.dto;

public record GameSteamTagSaveParam (
        int appId,
        int tagId,
        int weight
) {}
