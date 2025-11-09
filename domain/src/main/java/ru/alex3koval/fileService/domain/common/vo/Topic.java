package ru.alex3koval.fileService.domain.common.vo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum Topic {
    FILE("file"),
    FILE_DLT("file.DLT");

    private final String value;

    public static Optional<Topic> of(String value) {
        return Arrays.stream(Topic.values())
            .filter(topic -> topic.value.equals(value))
            .findFirst();
    }
}
