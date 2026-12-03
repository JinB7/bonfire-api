package io.github.jinb7.gamecuration.domain.tag.mapper;

import io.github.jinb7.gamecuration.domain.tag.model.TagAxisRow;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TagMapper {
    List<TagAxisRow> findAllWithAxes();
}
