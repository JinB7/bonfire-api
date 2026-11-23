package io.github.jinb7.gamecuration.external.steam;

import io.github.jinb7.gamecuration.external.steam.dto.SteamGetItemsResponse.StoreItem;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 실제 Steam API를 호출하는 테스트 (네트워크 필요).
 */
class SteamClientTest {

    private static final int ELDEN_RING_APP_ID = 1245620;

    private static final String IMAGE_BASE_URL = "https://shared.akamai.steamstatic.com/store_item_assets/";

    private final SteamClient steamClient = new SteamClient(RestClient.builder(), IMAGE_BASE_URL);

    @Test
    void getItem_실제_Steam_API_응답을_DTO로_역직렬화한다() {
        StoreItem item = steamClient.getItem(ELDEN_RING_APP_ID);
        System.out.println("Steam GetItems 결과: " + item);

        assertThat(item).isNotNull();
        assertThat(item.appid()).isEqualTo(ELDEN_RING_APP_ID);

        assertThat(item.basicInfo()).isNotNull();
        assertThat(item.basicInfo().shortDescription())
                .isNotBlank()
                .containsPattern("[가-힣]"); // language=koreana 적용 확인

        assertThat(item.assets()).isNotNull();
        assertThat(item.assets().assetUrlFormat()).contains("${FILENAME}");
        assertThat(item.assets().header()).isNotBlank();
    }
}
