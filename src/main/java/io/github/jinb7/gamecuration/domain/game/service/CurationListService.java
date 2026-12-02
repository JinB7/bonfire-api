package io.github.jinb7.gamecuration.domain.game.service;

import io.github.jinb7.gamecuration.domain.game.dto.CurationList;
import io.github.jinb7.gamecuration.domain.game.dto.CurationListCreateRequest;
import io.github.jinb7.gamecuration.domain.game.dto.CurationListGameItem;
import io.github.jinb7.gamecuration.domain.game.dto.CurationListSummaryResponse;
import io.github.jinb7.gamecuration.domain.game.mapper.CurationListMapper;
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


        List<CurationListGameItem> items = request.games().stream()
                .map(game -> new CurationListGameItem(listId, game.appId(), game.comment(), game.sortOrder()))
                .toList();
        curationListMapper.insertCurationListGameItems(items);
    }

    public List<CurationListSummaryResponse> getCurationLists() {
        return curationListMapper.findCurationListSummaries();
    }

}
