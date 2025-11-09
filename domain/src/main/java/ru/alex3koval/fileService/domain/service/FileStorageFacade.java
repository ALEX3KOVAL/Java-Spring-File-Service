package ru.alex3koval.fileService.domain.service;

import reactor.core.publisher.Mono;
import ru.alex3koval.fileService.domain.service.dto.UploadFileDTO;
import ru.alex3koval.fileService.domain.vo.Bucket;

public interface FileStorageFacade {
    Mono<Void> add(UploadFileDTO dto);

    String buildLink(
        Bucket bucket,
        String filename
    );

    Mono<byte[]> getFile(
        Bucket bucket,
        String filename
    );
}
