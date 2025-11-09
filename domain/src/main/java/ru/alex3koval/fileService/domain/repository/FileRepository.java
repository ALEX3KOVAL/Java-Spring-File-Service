package ru.alex3koval.fileService.domain.repository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.alex3koval.fileService.domain.common.vo.SearchContext;
import ru.alex3koval.fileService.domain.repository.dto.CreateFileWDTO;
import ru.alex3koval.fileService.domain.repository.dto.FileRDTO;

public interface FileRepository<ID> {
    Mono<FileRDTO<ID>> get(ID id);
    Flux<FileRDTO<ID>> getAll(SearchContext searchContext);

    Mono<ID> add(CreateFileWDTO dto);
}
