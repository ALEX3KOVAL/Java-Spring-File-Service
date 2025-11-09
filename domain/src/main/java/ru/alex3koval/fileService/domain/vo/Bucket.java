package ru.alex3koval.fileService.domain.vo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum Bucket {
    PUBLIC((short)0),
    PRIVATE((short)1);

    private final short value;

    public static Optional<Bucket> of(short value) {
        return Arrays
            .stream(Bucket.values())
            .filter(bucket -> bucket.value == value)
            .findFirst();
    }
}
