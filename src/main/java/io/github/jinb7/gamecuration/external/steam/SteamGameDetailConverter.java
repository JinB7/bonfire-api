package io.github.jinb7.gamecuration.external.steam;

import io.github.jinb7.gamecuration.domain.game.dto.GameDetailBundle;
import io.github.jinb7.gamecuration.domain.game.dto.GameDetailSaveParam;
import io.github.jinb7.gamecuration.domain.game.dto.GameScreenshotSaveParam;
import io.github.jinb7.gamecuration.domain.game.dto.GameSteamTagSaveParam;
import io.github.jinb7.gamecuration.external.steam.dto.SteamGetItemsResponse.Screenshots;
import io.github.jinb7.gamecuration.external.steam.dto.SteamGetItemsResponse.StoreItem;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Stream;

@Component
public class SteamGameDetailConverter {

    private static final int MAX_SCREENSHOTS = 5;

    private final String imageBaseUrl;

    public SteamGameDetailConverter( @Value("${steam.image-base-url}") String imageBaseUrl){
        this.imageBaseUrl = imageBaseUrl;
    }

    public GameDetailBundle toBundle(int appId, StoreItem item) {

        if (item == null) {
            return GameDetailBundle.empty(appId);
        }

        return new GameDetailBundle(
                toDetail(appId, item),
                toScreenshots(appId, item),
                toTags(appId,item)
        );
    }

    private GameDetailSaveParam toDetail(int appId, StoreItem item) {
        String shortDescription = item.basicInfo() == null
                ? null
                : item.basicInfo().shortDescription();

        String headerImageUrl = item.assets() == null
                ? null
                : toImageUrl(item.assets().assetUrlFormat(), item.assets().header());

        return new GameDetailSaveParam(appId, shortDescription, headerImageUrl);
    }

    private List<GameScreenshotSaveParam> toScreenshots(int appId, StoreItem item) {
        Screenshots screenshots = item.screenshots();
        if (screenshots == null) {
            return List.of();
        }

        return Stream.concat(
                        orEmpty(screenshots.allAgesScreenshots()).stream(),
                        orEmpty(screenshots.matureContentScreenshots()).stream())
                .limit(MAX_SCREENSHOTS)
                .map(s -> new GameScreenshotSaveParam(appId, s.ordinal(), toScreenshotUrl(s.filename())))
                .toList();
    }

    private static <T> List<T> orEmpty(List<T> list) {
        return list == null ? List.of() : list;
    }

    private String toImageUrl(String assetUrlFormat, String filename) {
        if (assetUrlFormat == null || filename == null) {
            return null;
        }
        return imageBaseUrl + assetUrlFormat.replace("${FILENAME}", filename);
    }

    private String toScreenshotUrl(String filename) {
        if (filename == null) {
            return null;
        }
        return imageBaseUrl + filename;
    }

    private List<GameSteamTagSaveParam> toTags(int appId, StoreItem item) {
        return orEmpty(item.tags()).stream()
                .map(t -> new GameSteamTagSaveParam(appId, t.tagid(), t.weight()))
                .toList();
    }

}
