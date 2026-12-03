package io.github.jinb7.gamecuration.domain.curation.service;

import io.github.jinb7.gamecuration.domain.curation.dto.*;
import io.github.jinb7.gamecuration.domain.curation.model.CurationList;
import io.github.jinb7.gamecuration.domain.curation.model.CurationListItem;
import io.github.jinb7.gamecuration.domain.curation.mapper.CurationListMapper;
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

    @Transactional
    public void createCurationList(CurationListCreateRequest request) {
        CurationList curationList = new CurationList(null, request.title(), request.intro());
        curationListMapper.insertCurationList(curationList);
        Integer listId = curationList.getId();

        curationListMapper.insertCurationListTags(listId, request.tagIds());


        List<CurationListItem> items = request.games().stream()
                .map(game -> new CurationListItem(listId, game.appId(), game.comment(), game.sortOrder()))
                .toList();
        curationListMapper.insertCurationListItems(items);
    }

    public List<CurationListSummaryResponse> getCurationLists() {
        return curationListMapper.findCurationListSummaries();
    }

    public CurationListDetailResponse getCurationListDetail(int id) {
        CurationListDetailResponse detail = curationListMapper.findCurationListDetail(id);
        if (detail == null) {
            throw new BusinessException(
                    ErrorCode.CURATION_LIST_NOT_FOUND, "존재하지 않는 큐레이션 리스트입니다. id=" + id);
        }
        return detail;
    }
}
