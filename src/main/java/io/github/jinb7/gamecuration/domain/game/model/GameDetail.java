package io.github.jinb7.gamecuration.domain.game.model;

public record GameDetail(
        int appId,
        String shortDescription,
        String headerImageUrl
) {}