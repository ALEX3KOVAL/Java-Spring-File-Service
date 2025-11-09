package ru.alex3koval.fileService.appImpl.command.factory;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import ru.alex3koval.fileService.appImpl.command.GetFileCommandImpl;
import ru.alex3koval.fileService.domain.command.GetFileCommand;
import ru.alex3koval.fileService.domain.service.FileService;
import ru.alex3koval.fileService.domain.service.FileStorageFacade;

@RequiredArgsConstructor
public class GetFileCommandFactory<ID> implements CommandFactory<GetFileCommand<Mono<byte[]>>, GetFileCommand.DTO<ID>> {
    private final FileService<ID> fileService;
    private final FileStorageFacade fileStorageFacade;

    @Override
    public GetFileCommand<Mono<byte[]>> create(GetFileCommand.DTO<ID> dto) {
        return new GetFileCommandImpl<>(
            fileService,
            fileStorageFacade,
            dto
        );
    }
}
