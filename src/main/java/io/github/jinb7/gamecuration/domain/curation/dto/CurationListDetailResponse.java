package io.github.jinb7.gamecuration.domain.curation.dto;

import lombok.Getter;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
public class CurationListDetailResponse {
    private int id;
    private Integer userId;
    private String title;
    private String intro;
    private OffsetDateTime createdAt;
    private List<String> tagNames;
    private List<CurationListItemResponse> games;
}
