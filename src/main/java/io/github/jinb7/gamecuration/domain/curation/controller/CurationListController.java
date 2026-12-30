package io.github.jinb7.gamecuration.domain.curation.controller;

import io.github.jinb7.gamecuration.domain.curation.dto.CurationListCreateRequest;
import io.github.jinb7.gamecuration.domain.curation.dto.CurationListDetailResponse;
import io.github.jinb7.gamecuration.domain.curation.dto.CurationListSummaryResponse;
import io.github.jinb7.gamecuration.domain.curation.dto.CurationListUpdateRequest;
import io.github.jinb7.gamecuration.domain.curation.service.CurationListService;
import io.github.jinb7.gamecuration.global.common.ApiResponse;
import io.github.jinb7.gamecuration.global.common.CursorPageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/curation-lists")
@RequiredArgsConstructor
public class CurationListController {
    private final CurationListService curationListService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Void> createCurationList(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody CurationListCreateRequest request) {
        Long memberId = jwt != null ? Long.valueOf(jwt.getSubject()) : null; // 비회원이면 null
        curationListService.createCurationList(memberId, request);
        return ApiResponse.ok(null);
    }

    @GetMapping
    public ApiResponse<CursorPageResponse<CurationListSummaryResponse>> getCurationLists(
            @RequestParam(required = false) Integer cursorId,
            @RequestParam(required = false) List<Integer> tagIds) {
        return ApiResponse.ok(curationListService.getCurationLists(cursorId, tagIds));
    }

    @GetMapping("/{id}")
    public ApiResponse<CurationListDetailResponse> getCurationListDetail(@AuthenticationPrincipal Jwt jwt, @PathVariable int id) {
        Long memberId = jwt != null ? Long.valueOf(jwt.getSubject()) : null;
        return ApiResponse.ok(curationListService.getCurationListDetail(memberId, id));
    }

    @PostMapping("/{id}/save")
    public ApiResponse<Void> saveCurationList(@AuthenticationPrincipal Jwt jwt, @PathVariable int id) {
        Long memberId = Long.valueOf(jwt.getSubject());
        curationListService.saveCurationList(memberId, id);
        return ApiResponse.ok(null);
    }

    @DeleteMapping("/{id}/save")
    public ApiResponse<Void> unsaveCurationList(@AuthenticationPrincipal Jwt jwt, @PathVariable int id) {
        Long memberId = Long.valueOf(jwt.getSubject());
        curationListService.unsaveCurationList(memberId, id);
        return ApiResponse.ok(null);
    }

    @PutMapping("/{id}")
    public ApiResponse<Void> updateCurationList(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable int id,
            @Valid @RequestBody CurationListUpdateRequest request) {
        Long memberId = Long.valueOf(jwt.getSubject());
        curationListService.updateCurationList(memberId, id, request);
        return ApiResponse.ok(null);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCurationList(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable int id) {
        Long memberId = Long.valueOf(jwt.getSubject());
        curationListService.deleteCurationList(memberId, id);
        return ApiResponse.ok(null);
    }

    @GetMapping("/me")
    public ApiResponse<List<CurationListSummaryResponse>> getMyCurationLists(
            @AuthenticationPrincipal Jwt jwt) {
        Long memberId = Long.valueOf(jwt.getSubject());
        return ApiResponse.ok(curationListService.getMyCurationLists(memberId));
    }

    @GetMapping("/me/saved")
    public ApiResponse<List<CurationListSummaryResponse>> getMySavedCurationLists(
            @AuthenticationPrincipal Jwt jwt) {
        Long memberId = Long.valueOf(jwt.getSubject());
        return ApiResponse.ok(curationListService.getMySavedCurationLists(memberId));
    }

}
