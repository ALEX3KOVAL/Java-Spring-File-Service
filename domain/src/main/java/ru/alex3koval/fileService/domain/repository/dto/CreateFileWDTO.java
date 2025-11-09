package ru.alex3koval.fileService.domain.repository.dto;

import ru.alex3koval.fileService.domain.vo.Bucket;
import ru.alex3koval.fileService.domain.vo.ContentType;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record CreateFileWDTO(
    String filename,
    ContentType contentType,
    Bucket bucket,
    LocalDate expiredAt,
    LocalDateTime createdAt
) {
}
