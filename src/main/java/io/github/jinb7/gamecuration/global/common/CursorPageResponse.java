package io.github.jinb7.gamecuration.global.common;

import java.util.List;

public record CursorPageResponse<T> (List<T> items, Integer nextCursor, boolean hasNext){
}
