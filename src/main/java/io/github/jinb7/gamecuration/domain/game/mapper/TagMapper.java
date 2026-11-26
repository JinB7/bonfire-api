package io.github.jinb7.gamecuration.domain.game.mapper;

import io.github.jinb7.gamecuration.domain.game.dto.TagAxisRow;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TagMapper {
    List<TagAxisRow> findAllWithAxes();
}
