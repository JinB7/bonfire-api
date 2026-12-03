package io.github.jinb7.gamecuration.domain.game.service;

import io.github.jinb7.gamecuration.domain.game.model.GameDetailBundle;
import io.github.jinb7.gamecuration.domain.game.mapper.GameDetailMapper;
import io.github.jinb7.gamecuration.domain.game.mapper.GameScreenshotMapper;
import io.github.jinb7.gamecuration.domain.game.mapper.GameSteamTagMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class GameDetailWriter {
    private final GameDetailMapper gameDetailMapper;
    private final GameScreenshotMapper gameScreenshotMapper;
    private final GameSteamTagMapper gameSteamTagMapper;

    @Transactional
    public void save(GameDetailBundle bundle) {
        int inserted = gameDetailMapper.insert(bundle.detail());
        if (inserted == 0) {
            return; // 동시에 들어온 다른 요청이 이미 저장함
        }

        if (!bundle.screenshots().isEmpty()) {
            gameScreenshotMapper.insertAll(bundle.screenshots());
        }

        if (!bundle.tags().isEmpty()) {
            gameSteamTagMapper.insertAll(bundle.tags());
        }

    }
}
