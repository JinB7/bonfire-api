package io.github.jinb7.gamecuration.domain.curation.service;

import io.github.jinb7.gamecuration.domain.curation.dto.*;
import io.github.jinb7.gamecuration.domain.curation.mapper.CurationListMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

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


        List<CurationListGameItem> items = request.games().stream()
                .map(game -> new CurationListGameItem(listId, game.appId(), game.comment(), game.sortOrder()))
                .toList();
        curationListMapper.insertCurationListGameItems(items);
    }

    public List<CurationListSummaryResponse> getCurationLists() {
        return curationListMapper.findCurationListSummaries();
    }

    public CurationListDetailResponse getCurationListDetail(int id) {
        CurationListDetailResponse detail = curationListMapper.findCurationListDetail(id);
        if (detail == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "존재하지 않는 큐레이션 리스트입니다. id=" + id);
        }
        return detail;
    }
}
