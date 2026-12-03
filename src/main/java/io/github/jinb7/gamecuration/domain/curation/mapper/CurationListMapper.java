package io.github.jinb7.gamecuration.domain.curation.mapper;

import io.github.jinb7.gamecuration.domain.curation.dto.CurationList;
import io.github.jinb7.gamecuration.domain.curation.dto.CurationListDetailResponse;
import io.github.jinb7.gamecuration.domain.curation.dto.CurationListGameItem;
import io.github.jinb7.gamecuration.domain.curation.dto.CurationListSummaryResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CurationListMapper {
    int insertCurationList(CurationList list);
    int insertCurationListTags(@Param("listId") Integer listId,
                               @Param("tagIds") List<Integer> tagIds);
    int insertCurationListGameItems(@Param("items") List<CurationListGameItem> items);

    List<CurationListSummaryResponse> findCurationListSummaries();

    CurationListDetailResponse findCurationListDetail(@Param("id") int id);
}
