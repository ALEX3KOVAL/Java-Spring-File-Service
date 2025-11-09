package ru.alex3koval.fileService.domain.repository.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record FileRDTO<ID>(
    ID id,
    String filename,
    LocalDate expiredAt,
    LocalDateTime createdAt
) {
}
