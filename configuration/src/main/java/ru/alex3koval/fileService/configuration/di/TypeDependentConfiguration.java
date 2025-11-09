package ru.alex3koval.fileService.configuration.di;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import reactor.core.publisher.Mono;
import ru.alex3koval.eventingContract.dto.CreateEventWDTO;
import ru.alex3koval.eventingImpl.factory.TransactionalOutBoxReactiveEventPusherFactory;
import ru.alex3koval.fileService.appImpl.command.factory.GetFileCommandFactory;
import ru.alex3koval.fileService.appImpl.service.FileServiceImpl;
import ru.alex3koval.fileService.domain.common.repository.EventRepository;
import ru.alex3koval.fileService.domain.repository.FileRepository;
import ru.alex3koval.fileService.domain.service.FileService;
import ru.alex3koval.fileService.domain.service.FileStorageFacade;
import ru.alex3koval.fileService.storage.repository.impl.FileRepositoryImpl;
import ru.alex3koval.fileService.storage.repository.impl.TransactionalOutboxRepositoryImpl;
import ru.alex3koval.fileService.storage.repository.orm.OrmEventRepository;
import ru.alex3koval.fileService.storage.repository.orm.OrmFileRepository;

import java.util.function.Function;

@Configuration
public class TypeDependentConfiguration {
    @Bean
    TransactionalOutBoxReactiveEventPusherFactory<Long> transactionalOutboxReactiveEventPusherFactory(
        @Qualifier("reactiveTransactionalOutBoxPushingFunction")
        Function<CreateEventWDTO, Mono<Long>> pushInDbFunction,
        ObjectMapper mapper
    ) {
        return new TransactionalOutBoxReactiveEventPusherFactory<>(
            pushInDbFunction,
            mapper
        );
    }

    @Bean("reactiveTransactionalOutBoxPushingFunction")
    @SneakyThrows
    Function<CreateEventWDTO, Mono<Long>> pushInDbFunction(
        EventRepository<Long> transactionalOutboxRepository
    ) {
        return transactionalOutboxRepository::add;
    }

    @Bean
    EventRepository<Long> transactionalOutboxRepository(
        OrmEventRepository<Long> ormRepository,
        R2dbcEntityTemplate template
    ) {
        return new TransactionalOutboxRepositoryImpl<>(ormRepository, template);
    }

    @Bean
    FileRepository<Long> fileRepository(
        OrmFileRepository<Long> ormRepository
    ) {
        return new FileRepositoryImpl<>(ormRepository);
    }

    @Bean
    GetFileCommandFactory<Long> getFileCommandFactory(
        FileService<Long> fileService,
        FileStorageFacade fileStorageFacade
    ) {
        return new GetFileCommandFactory<>(
            fileService,
            fileStorageFacade
        );
    }

    @Bean
    FileService<Long> fileService(
        FileRepository<Long> repository
    ) {
        return new FileServiceImpl<>(repository);
    }
}
