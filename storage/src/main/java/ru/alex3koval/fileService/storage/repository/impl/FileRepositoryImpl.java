package ru.alex3koval.fileService.storage.repository.impl;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.alex3koval.fileService.domain.common.vo.SearchContext;
import ru.alex3koval.fileService.domain.repository.FileRepository;
import ru.alex3koval.fileService.domain.repository.dto.CreateFileWDTO;
import ru.alex3koval.fileService.domain.repository.dto.FileRDTO;
import ru.alex3koval.fileService.storage.entity.File;
import ru.alex3koval.fileService.storage.repository.orm.OrmFileRepository;

@RequiredArgsConstructor
public class FileRepositoryImpl<ID> implements FileRepository<ID> {
    private final OrmFileRepository<ID> ormRepository;

    @Override
    public Mono<FileRDTO<ID>> get(ID id) {
        return ormRepository
            .findById(id)
            .map(this::toRdto);
    }

    @Override
    public Flux<FileRDTO<ID>> getAll(SearchContext searchContext) {
        return ormRepository
            .findAllWithPageable(searchContext)
            .map(this::toRdto);
    }

    @Override
    public Mono<ID> add(CreateFileWDTO dto) {
        return ormRepository
            .saveWithReturning(toEntity(dto))
            .map(File::getId);
    }

    private FileRDTO<ID> toRdto(File<ID> entity) {
        return new FileRDTO<>(
            entity.getId(),
            entity.getFilename(),
            entity.getExpiredAt(),
            entity.getCreatedAt()
        );
    }

    private File<ID> toEntity(CreateFileWDTO dto) {
        return new File<>(
            dto.filename(),
            dto.contentType(),
            dto.bucket(),
            dto.expiredAt(),
            dto.createdAt(),
            dto.createdAt()
        );
    }
}
