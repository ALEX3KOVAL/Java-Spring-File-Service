package ru.alex3koval.fileService.domain.entity;

import ru.alex3koval.fileService.domain.vo.Bucket;

public record File<ID>(
    ID id,
    String filename,
    Bucket bucket
) {
}
