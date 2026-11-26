package io.github.jinb7.gamecuration.domain.game.controller;

import io.github.jinb7.gamecuration.domain.game.dto.GameDetailResponse;
import io.github.jinb7.gamecuration.domain.game.service.GameDetailService;
import io.github.jinb7.gamecuration.global.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/games")
@RequiredArgsConstructor
public class GameDetailController {
    private final GameDetailService gameDetailService;

    @GetMapping("/{appId}/detail")
    public ApiResponse<GameDetailResponse> getGameDetail(@PathVariable int appId){
        return ApiResponse.ok(gameDetailService.getGameDetail(appId));
    }
}
