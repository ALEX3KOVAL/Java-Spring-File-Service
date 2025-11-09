package ru.alex3koval.fileService.appImpl.command;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import ru.alex3koval.fileService.domain.command.GetFileCommand;
import ru.alex3koval.fileService.domain.service.FileService;
import ru.alex3koval.fileService.domain.service.FileStorageFacade;

@RequiredArgsConstructor
public class GetFileCommandImpl<ID> implements GetFileCommand<Mono<byte[]>> {
    private final FileService<ID> fileService;
    private final FileStorageFacade fileStorage;
    private final GetFileCommand.DTO<ID> dto;

    @Override
    public Mono<byte[]> execute() {
        return fileService
            .get(dto.getId())
            .flatMap(entity ->
                fileStorage.getFile(
                    entity.bucket(),
                    entity.filename()
                )
            );
    }
}
