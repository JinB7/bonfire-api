package io.github.jinb7.gamecuration.domain.curation.mapper;

import io.github.jinb7.gamecuration.domain.curation.model.CurationList;
import io.github.jinb7.gamecuration.domain.curation.dto.CurationListDetailResponse;
import io.github.jinb7.gamecuration.domain.curation.model.CurationListItem;
import io.github.jinb7.gamecuration.domain.curation.dto.CurationListSummaryResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CurationListMapper {
    int insertCurationList(CurationList list);
    int insertCurationListTags(@Param("listId") Integer listId,
                               @Param("tagIds") List<Integer> tagIds);

    int insertCurationListItems(@Param("items") List<CurationListItem> items);

    List<CurationListSummaryResponse> findCurationListSummaries(@Param("cursorId") Integer cursorId,
                                                                @Param("size") int size,
                                                                @Param("tagIds") List<Integer> tagIds);

    CurationListDetailResponse findCurationListDetail(@Param("memberId") Long memberId, @Param("id") int id);

    boolean existsById(@Param("id") int id);

    int insertCurationListSave(@Param("memberId") Long memberId, @Param("listId") int listId);

    int deleteCurationListSave(@Param("memberId") Long memberId, @Param("listId") int listId);

    int updateCurationList(@Param("memberId") Long memberId,
                           @Param("id") int id,
                           @Param("title") String title,
                           @Param("intro") String intro);

    int deleteCurationListTags(@Param("listId") Integer listId);

    int deleteCurationListItems(@Param("listId") Integer listId);

    int deleteCurationList(@Param("memberId") Long memberId, @Param("id") Integer id);

    List<CurationListSummaryResponse> findCurationListSummariesByMemberId(@Param("memberId") Long memberId);

    List<CurationListSummaryResponse> findSavedCurationListSummariesByMemberId(@Param("memberId") Long memberId);
}
