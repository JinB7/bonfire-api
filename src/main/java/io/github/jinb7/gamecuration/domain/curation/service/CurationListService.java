package io.github.jinb7.gamecuration.domain.curation.service;

import io.github.jinb7.gamecuration.domain.curation.dto.*;
import io.github.jinb7.gamecuration.domain.curation.model.CurationList;
import io.github.jinb7.gamecuration.domain.curation.model.CurationListItem;
import io.github.jinb7.gamecuration.domain.curation.mapper.CurationListMapper;
import io.github.jinb7.gamecuration.global.common.CursorPageResponse;
import io.github.jinb7.gamecuration.global.exception.BusinessException;
import io.github.jinb7.gamecuration.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CurationListService {
    private final CurationListMapper curationListMapper;
    private static final int PAGE_SIZE = 20;

    @Transactional
    public void createCurationList(Long memberId, CurationListCreateRequest request) {
        CurationList curationList = new CurationList(memberId, request.title(), request.intro());
        curationListMapper.insertCurationList(curationList);
        Integer listId = curationList.getId();

        curationListMapper.insertCurationListTags(listId, request.tagIds());


        List<CurationListItem> items = request.games().stream()
                .map(game -> new CurationListItem(listId, game.appId(), game.comment(), game.sortOrder()))
                .toList();
        curationListMapper.insertCurationListItems(items);
    }

    public CursorPageResponse<CurationListSummaryResponse> getCurationLists(Integer cursorId, List<Integer> tagIds) {

        List<CurationListSummaryResponse> rows =
                curationListMapper.findCurationListSummaries(cursorId, PAGE_SIZE + 1, tagIds);

        boolean hasNext = rows.size() > PAGE_SIZE;
        List<CurationListSummaryResponse> items = hasNext ? rows.subList(0, PAGE_SIZE) : rows;
        Integer nextCursor = hasNext ? items.getLast().id() : null;

        return new CursorPageResponse<>(items, nextCursor, hasNext);
    }

    public CurationListDetailResponse getCurationListDetail(Long memberId, int id) {
        CurationListDetailResponse detail = curationListMapper.findCurationListDetail(memberId, id);
        if (detail == null) {
            throw new BusinessException(
                    ErrorCode.CURATION_LIST_NOT_FOUND, "존재하지 않는 큐레이션 리스트입니다. id=" + id);
        }
        return detail;
    }

    public void saveCurationList(Long memberId, int id) {
        if (!curationListMapper.existsById(id)) {
            throw new BusinessException(
                    ErrorCode.CURATION_LIST_NOT_FOUND, "존재하지 않는 큐레이션 리스트입니다. id=" + id);
        }
        curationListMapper.insertCurationListSave(memberId, id);
    }

    public void unsaveCurationList(Long memberId, int id) {
        curationListMapper.deleteCurationListSave(memberId, id);
    }

    @Transactional
    public void updateCurationList(Long memberId, int id, CurationListUpdateRequest request) {
        int updated = curationListMapper.updateCurationList(memberId, id, request.title(), request.intro());
        // 0건이면 리스트가 없거나 작성자가 아님
        if (updated == 0) {
            if (!curationListMapper.existsById(id)) {
                throw new BusinessException(
                        ErrorCode.CURATION_LIST_NOT_FOUND, "존재하지 않는 큐레이션 리스트입니다. id=" + id);
            }
            throw new BusinessException(ErrorCode.CURATION_LIST_FORBIDDEN);
        }

        curationListMapper.deleteCurationListTags(id);
        curationListMapper.insertCurationListTags(id, request.tagIds());

        List<CurationListItem> items = request.games().stream()
                .map(game -> new CurationListItem(id, game.appId(), game.comment(), game.sortOrder()))
                .toList();
        curationListMapper.deleteCurationListItems(id);
        curationListMapper.insertCurationListItems(items);
    }

    public void deleteCurationList(Long memberId, int id) {
        int deleted = curationListMapper.deleteCurationList(memberId, id);
        // 0건이면 리스트가 없거나 작성자가 아님
        if (deleted == 0) {
            if (!curationListMapper.existsById(id)) {
                throw new BusinessException(
                        ErrorCode.CURATION_LIST_NOT_FOUND, "존재하지 않는 큐레이션 리스트입니다. id=" + id);
            }
            throw new BusinessException(ErrorCode.CURATION_LIST_FORBIDDEN);
        }
    }

    public List<CurationListSummaryResponse> getMyCurationLists(Long memberId) {
        return curationListMapper.findCurationListSummariesByMemberId(memberId);
    }

    public List<CurationListSummaryResponse> getMySavedCurationLists(Long memberId) {
        return curationListMapper.findSavedCurationListSummariesByMemberId(memberId);
    }

}
