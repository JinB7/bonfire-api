package io.github.jinb7.gamecuration.domain.game.service;

import io.github.jinb7.gamecuration.domain.game.model.GameDetailBundle;
import io.github.jinb7.gamecuration.domain.game.dto.GameDetailResponse;
import io.github.jinb7.gamecuration.domain.game.mapper.GameDetailMapper;
import io.github.jinb7.gamecuration.domain.game.mapper.GameMapper;
import io.github.jinb7.gamecuration.external.steam.SteamClient;
import io.github.jinb7.gamecuration.external.steam.SteamGameDetailConverter;
import io.github.jinb7.gamecuration.external.steam.dto.SteamGetItemsResponse.StoreItem;
import io.github.jinb7.gamecuration.global.exception.BusinessException;
import io.github.jinb7.gamecuration.global.exception.ErrorCode;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GameDetailService {
    private final GameDetailMapper gameDetailMapper;
    private final GameMapper gameMapper;
    private final SteamClient steamClient;
    private final SteamGameDetailConverter steamGameDetailConverter;
    private final GameDetailWriter gameDetailWriter;

    public GameDetailResponse getGameDetail(int appId){
        // DB에 있으면 바로 반환
        GameDetailResponse detail = gameDetailMapper.findByAppId(appId);
        if (detail != null){
            return detail;
        }

        // games에 없는 게임이면 404
        if (!gameMapper.existsByAppId(appId)) {
            throw new BusinessException(
                    ErrorCode.GAME_NOT_FOUND, "존재하지 않는 게임입니다. appId=" + appId);
        }

        // Steam에서 가져와서 저장
        GameDetailBundle bundle = fetchFromSteam(appId);
        gameDetailWriter.save(bundle);

        // 저장된 값을 다시 조회해서 반환
        return gameDetailMapper.findByAppId(appId);
    }

    private GameDetailBundle fetchFromSteam(int appId) {
        StoreItem item = steamClient.getItem(appId);

        return steamGameDetailConverter.toBundle(appId, item);
    }

}
