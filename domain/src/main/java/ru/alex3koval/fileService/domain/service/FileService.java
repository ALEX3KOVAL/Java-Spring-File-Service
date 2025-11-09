package ru.alex3koval.fileService.domain.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.alex3koval.fileService.domain.common.vo.SearchContext;
import ru.alex3koval.fileService.domain.entity.File;
import ru.alex3koval.fileService.domain.repository.dto.CreateFileWDTO;
import ru.alex3koval.fileService.domain.vo.Bucket;

public interface FileService<ID> {
    Mono<File<ID>> get(ID id);
    Flux<File<ID>> getAll(SearchContext searchContext);
    Mono<ID> delete(ID id, String name, Bucket bucket, boolean onlyExpired);

    Mono<ID> create(CreateFileWDTO dto);
}
