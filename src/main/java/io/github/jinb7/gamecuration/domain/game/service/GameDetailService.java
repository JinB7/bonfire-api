package io.github.jinb7.gamecuration.domain.game.service;

import io.github.jinb7.gamecuration.domain.game.dto.GameDetailResponse;
import io.github.jinb7.gamecuration.domain.game.mapper.GameDetailMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GameDetailService {
    private final GameDetailMapper gameDetailMapper;

    public GameDetailResponse getGameDetail(int appId){
        GameDetailResponse detail = gameDetailMapper.findByAppId(appId);
//        if (detail == null){
//
//        }
        return detail;
    }
}
