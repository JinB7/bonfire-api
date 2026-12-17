package io.github.jinb7.gamecuration.domain.curation.model;

import lombok.Getter;

@Getter
public class CurationList {

    private Integer id;
    private Long memberId; // 비회원이면 null
    private String title;
    private String intro;

    public CurationList(Long memberId, String title, String intro) {
        this.memberId = memberId;
        this.title = title;
        this.intro = intro;
    }
}