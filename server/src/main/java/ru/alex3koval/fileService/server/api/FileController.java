package ru.alex3koval.fileService.server.api;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import ru.alex3koval.eventingImpl.factory.TransactionalOutBoxReactiveEventPusherFactory;
import ru.alex3koval.fileService.appImpl.command.factory.GetFileCommandFactory;
import ru.alex3koval.fileService.appImpl.service.RetryService;
import ru.alex3koval.fileService.configuration.AppEnvironment;
import ru.alex3koval.fileService.domain.command.GetFileCommand;
import ru.alex3koval.fileService.domain.common.exception.DomainException;

@RestController
@RequestMapping("file")
@Slf4j
public class FileController {
    private final AppEnvironment appEnv;

    private final GetFileCommandFactory<Long> getFileCommandFactory;
    private final TransactionalOutBoxReactiveEventPusherFactory<?> transactionalOutBoxEventPusherFactory;

    private final RetryService retryService;

    public FileController(
        AppEnvironment appEnv,

        @Lazy TransactionalOutBoxReactiveEventPusherFactory<?> transactionalOutBoxEventPusherFactory,
        GetFileCommandFactory<Long> getFileCommandFactory,

        @Qualifier("fileRetry") RetryService retryService
    ) {
        this.appEnv = appEnv;

        this.transactionalOutBoxEventPusherFactory = transactionalOutBoxEventPusherFactory;
        this.getFileCommandFactory = getFileCommandFactory;

        this.retryService = retryService;
    }

    @GetMapping
    public Mono<ResponseEntity<?>> getFile(@RequestParam long id) throws DomainException {
        GetFileCommand.DTO<Long> dto = new GetFileCommand.DTO<>(id);

        return getFileCommandFactory
            .create(dto)
            .execute()
            .map(bytes -> ResponseEntity.ok().body(1L));
    }

    @PostMapping
    public Mono<ResponseEntity<?>> uploadFile() {

    }
}
