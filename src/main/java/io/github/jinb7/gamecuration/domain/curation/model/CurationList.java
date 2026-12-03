package io.github.jinb7.gamecuration.domain.curation.model;

import lombok.Getter;

@Getter
public class CurationList {

    private Integer id;
    private Integer userId;
    private String title;
    private String intro;

    public CurationList(Integer userId, String title, String intro) {
        this.userId = userId;
        this.title = title;
        this.intro = intro;
    }
}