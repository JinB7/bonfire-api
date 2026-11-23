package io.github.jinb7.gamecuration.domain.game.dto;

public record GameDetailSaveParam(
        int appId,
        String shortDescription,
        String headerImageUrl
) {}