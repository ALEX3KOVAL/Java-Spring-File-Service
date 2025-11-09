package ru.alex3koval.fileService.storage.repository.orm;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.alex3koval.fileService.domain.common.vo.SearchContext;
import ru.alex3koval.fileService.storage.entity.File;

public interface OrmFileRepository<ID> extends ReactiveCrudRepository<File<ID>, ID> {
    @Query("INSERT INTO file (filename, content_type, bucket, expired_at, created_at) VALUES (:#{#file.filename}, :#{#file.contentType}, :#{#file.bucket}, :#{#file.expiredAt}, :#{#file.createdAt}) RETURNING *")
    Mono<File<ID>> saveWithReturning(
        @Param("file") File<ID> file
    );

    @Query("SELECT * FROM file ORDER BY id OFFSET :#{#pageable.offset} LIMIT :#{#pageable.limit}")
    Flux<File<ID>> findAllWithPageable(
        @Param("pageable") SearchContext pageable
    );
}
