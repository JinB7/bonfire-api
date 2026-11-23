package io.github.jinb7.gamecuration.external.steam;
import io.github.jinb7.gamecuration.external.steam.dto.SteamGetItemsResponse.StoreItem;
import io.github.jinb7.gamecuration.external.steam.dto.SteamGetItemsResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class SteamClient {

    private static final String BASE_URL = "https://api.steampowered.com";

    private final RestClient restClient;


    public SteamClient(RestClient.Builder builder) {
        this.restClient = builder.baseUrl(BASE_URL).build();
    }

    public StoreItem getItem(int appId) {
        SteamGetItemsResponse response = requestItems(appId);

        if (response == null || response.response() == null) {
            return null;
        }

        List<StoreItem> items = response.response().storeItems();
        if (items == null || items.isEmpty()) {
            return null;
        }
        return items.get(0);
    }

    private SteamGetItemsResponse requestItems(int appId) {
        String inputJson = """
                {
                  "ids": [
                    { "appid": %d }
                  ],
                  "context": {
                    "language": "koreana",
                    "country_code": "KR"
                  },
                  "data_request": {
                    "include_basic_info": true,
                    "include_assets": true,
                    "include_screenshots": true,
                    "include_tag_count": 20
                  }
                }
                """.formatted(appId).replaceAll("\\s+", "");

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/IStoreBrowseService/GetItems/v1/")
                        .queryParam("input_json", "{inputJson}")
                        .build(inputJson))
                .retrieve()
                .body(SteamGetItemsResponse.class);
    }

}
