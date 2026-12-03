package io.github.jinb7.gamecuration.domain.tag.controller;

import io.github.jinb7.gamecuration.domain.tag.dto.TagAxisResponse;
import io.github.jinb7.gamecuration.domain.tag.service.TagService;
import io.github.jinb7.gamecuration.global.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
public class TagController {
    private final TagService tagService;

    @GetMapping
    public ApiResponse<List<TagAxisResponse>> getTagAxes() {
        return ApiResponse.ok(tagService.getTagAxes());
    }
}
