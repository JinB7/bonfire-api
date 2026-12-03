package io.github.jinb7.gamecuration.domain.tag.dto;

import java.util.List;

public record TagAxisResponse (int id, String name, int maxSelect, List<TagResponse> tags) {
}
