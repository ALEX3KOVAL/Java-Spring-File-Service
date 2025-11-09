package ru.alex3koval.fileService.domain.vo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.Optional;

@RequiredArgsConstructor
@Getter
public enum ContentType {
    PNG("png", "image/png"),
    TXT("txt", "text/plain"),
    MP4("mp4", "video/mp4"),
    JPEG("jpg", "image/jpeg"),
    XLSX("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"),
    PDF("pdf", "application/pdf"),
    CVS("csv", "text/csv");

    private final String value;
    private final String mimeType;

    public static Optional<ContentType> of(String value) {
        return Arrays.stream(ContentType.values())
            .filter(status -> status.value.equals(value))
            .findFirst();
    }
}
