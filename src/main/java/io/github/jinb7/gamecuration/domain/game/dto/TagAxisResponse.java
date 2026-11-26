package io.github.jinb7.gamecuration.domain.game.dto;

import java.util.List;

public record TagAxisResponse (int id, String name, List<TagResponse> tags) {
}
