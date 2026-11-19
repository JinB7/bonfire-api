package io.github.jinb7.gamecuration.domain.game.mapper;

import io.github.jinb7.gamecuration.domain.game.dto.GameDetailResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GameDetailMapper {
    GameDetailResponse findByAppId(@Param("appId") int appId);
}
