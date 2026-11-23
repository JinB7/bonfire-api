package io.github.jinb7.gamecuration.external.steam.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record SteamGetItemsResponse(Response response) {

    public record Response(
            @JsonProperty("store_items") List<StoreItem> storeItems) {}

    public record StoreItem(
            int appid,
            @JsonProperty("basic_info") BasicInfo basicInfo,
            Assets assets,
            Screenshots screenshots,
            List<Tag> tags) {}


    public record BasicInfo(
            @JsonProperty("short_description") String shortDescription) {}

    public record Assets(
            @JsonProperty("asset_url_format") String assetUrlFormat,
            String header) {}

    public record Screenshots(
            @JsonProperty("all_ages_screenshots") List<Screenshot> allAgesScreenshots,
            @JsonProperty("mature_content_screenshots") List<Screenshot> matureContentScreenshots) {}

    public record Screenshot(String filename, int ordinal) {}

    public record Tag(int tagid, int weight) {}
}