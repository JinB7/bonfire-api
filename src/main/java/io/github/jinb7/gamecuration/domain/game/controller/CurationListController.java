package io.github.jinb7.gamecuration.domain.game.controller;

import io.github.jinb7.gamecuration.domain.game.dto.CurationListCreateRequest;
import io.github.jinb7.gamecuration.domain.game.dto.CurationListDetailResponse;
import io.github.jinb7.gamecuration.domain.game.dto.CurationListSummaryResponse;
import io.github.jinb7.gamecuration.domain.game.service.CurationListService;
import io.github.jinb7.gamecuration.global.common.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/curation-lists")
@RequiredArgsConstructor
public class CurationListController {
    private final CurationListService curationListService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Void> createCurationList(@Valid @RequestBody CurationListCreateRequest request) {
        curationListService.createCurationList(request);
        return ApiResponse.ok(null);
    }

    @GetMapping
    public ApiResponse<List<CurationListSummaryResponse>> getCurationLists() {
        return ApiResponse.ok(curationListService.getCurationLists());
    }

    @GetMapping("/{id}")
    public ApiResponse<CurationListDetailResponse> getCurationListDetail(@PathVariable int id) {
        return ApiResponse.ok(curationListService.getCurationListDetail(id));
    }
}
