package ru.alex3koval.fileService.appImpl.service;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.alex3koval.fileService.domain.common.vo.SearchContext;
import ru.alex3koval.fileService.domain.entity.File;
import ru.alex3koval.fileService.domain.repository.FileRepository;
import ru.alex3koval.fileService.domain.repository.dto.CreateFileWDTO;
import ru.alex3koval.fileService.domain.repository.dto.FileRDTO;
import ru.alex3koval.fileService.domain.service.FileService;
import ru.alex3koval.fileService.domain.vo.Bucket;

@RequiredArgsConstructor
public class FileServiceImpl<ID> implements FileService<ID> {
    private final FileRepository<ID> repository;

    @Override
    public Mono<File<ID>> get(ID id) {
        return repository
            .get(id)
            .map(this::toEntity);
    }

    @Override
    public Flux<File<ID>> getAll(SearchContext searchContext) {
        return repository
            .getAll(searchContext)
            .map(this::toEntity);
    }

    @Override
    public Mono<ID> delete(ID id, String name, Bucket bucket, boolean onlyExpired) {
        return null;
    }

    @Override
    public Mono<ID> create(CreateFileWDTO dto) {
        return repository.add(dto);
    }

    private File<ID> toEntity(FileRDTO<ID> dto) {
        return new File<>(
            dto.id()
        );
    }
}
