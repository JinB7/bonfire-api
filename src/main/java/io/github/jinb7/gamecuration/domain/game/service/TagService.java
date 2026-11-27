package io.github.jinb7.gamecuration.domain.game.service;

import io.github.jinb7.gamecuration.domain.game.dto.TagAxisResponse;
import io.github.jinb7.gamecuration.domain.game.dto.TagAxisRow;
import io.github.jinb7.gamecuration.domain.game.dto.TagResponse;
import io.github.jinb7.gamecuration.domain.game.mapper.TagMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TagService {
    private final TagMapper tagMapper;

    public List<TagAxisResponse> getTagAxes() {
        List<TagAxisRow> rows = tagMapper.findAllWithAxes();
        Map<Integer, TagAxisResponse> axes = new LinkedHashMap<>();

        for (TagAxisRow row : rows) {
            if (!axes.containsKey(row.getAxisId())) {
                axes.put(row.getAxisId(),
                        new TagAxisResponse(row.getAxisId(), row.getAxisName(), row.getAxisMaxSelect(), new ArrayList<>()));
            }

            axes.get(row.getAxisId())
                    .tags()
                    .add(new TagResponse(row.getTagId(), row.getTagName()));
        }

        return new ArrayList<>(axes.values());
    }
}
