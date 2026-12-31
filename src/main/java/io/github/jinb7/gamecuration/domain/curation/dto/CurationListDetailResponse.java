package io.github.jinb7.gamecuration.domain.curation.dto;

import lombok.Getter;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
public class CurationListDetailResponse {
    private int id;
    private Long memberId;
    private String title;
    private String intro;
    private OffsetDateTime createdAt;
    private List<String> tagNames;
    private List<Integer> tagIds;
    private List<CurationListItemResponse> games;
    private boolean saved;
    private int saveCount;
}
