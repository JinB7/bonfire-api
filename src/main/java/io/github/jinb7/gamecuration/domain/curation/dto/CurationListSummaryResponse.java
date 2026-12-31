package io.github.jinb7.gamecuration.domain.curation.dto;

import java.util.List;

public record CurationListSummaryResponse(
        int id,
        String title,
        String intro,
        int gameCount,
        String headerImageUrl,
        List<String> previewGameNames,
        List<String> tagNames,
        int saveCount
) {
    public CurationListSummaryResponse {
        previewGameNames = previewGameNames == null ? List.of() : previewGameNames;
        tagNames = tagNames == null ? List.of() : tagNames;
    }
}
