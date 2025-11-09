package ru.alex3koval.fileService.domain.service.dto;

import ru.alex3koval.fileService.domain.vo.Bucket;
import ru.alex3koval.fileService.domain.vo.ContentType;

import java.time.LocalDate;
import java.util.Optional;

public record UploadFileDTO(
    String filename,
    ContentType contentType,
    Optional<LocalDate> expiredAt,
    byte[] bytes,
    Bucket bucket
) {
}
