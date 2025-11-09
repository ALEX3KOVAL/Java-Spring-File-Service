package ru.alex3koval.fileService.domain.common.vo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SearchContext {
    private final int limit;
    @Getter
    private final int page;

    public long getOffset() {
        return ((long) limit * page);
    }
}
