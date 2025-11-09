package ru.alex3koval.fileService.configuration.di.appImplModule.serialization;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Scope;
import ru.alex3koval.fileService.appImpl.model.RetryConfigurations;
import ru.alex3koval.fileService.appImpl.model.S3Configurations;
import ru.alex3koval.fileService.appImpl.service.RetryService;
import ru.alex3koval.fileService.appImpl.service.factory.RetryServiceFactory;
import ru.alex3koval.fileService.configuration.AppEnvironment;
import ru.alex3koval.fileService.configuration.di.appImplModule.client.S3ClientConfiguration;

import java.util.AbstractMap;
import java.util.Map;
import java.util.stream.Collectors;

@Configuration
@Import({
    SerializationConfiguration.class,
    JacksonConfiguration.class,
    S3ClientConfiguration.class
})
@RequiredArgsConstructor
public class AppImplModuleConfiguration {
    private final AppEnvironment appEnv;

    @Bean
    S3Configurations s3Configurations() {
        return new S3Configurations(
            appEnv.s3().login(),
            appEnv.s3().password(),
            appEnv.s3()
                .hostProps()
                .entrySet()
                .stream()
                .map(entry ->
                    new AbstractMap.SimpleEntry<>(
                        entry.getKey(),
                        new S3Configurations.HostProps(
                            entry.getValue().host(),
                            entry.getValue().region(),
                            entry.getValue().bucket(),
                            entry.getValue().bucketUrl(),
                            entry.getValue().duration(),
                            entry.getValue().pathToFolder()
                        )
                    )
                )
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))
        );
    }

    @Bean
    RetryConfigurations retryConfigProperties() {
        return new RetryConfigurations(
            appEnv
                .retry()
                .entrySet()
                .stream()
                .map(entry -> {
                    AppEnvironment.RetryProps props = entry.getValue();

                    return new AbstractMap.SimpleEntry<>(
                        entry.getKey(),
                        new RetryConfigurations.Props(props.maxAttempts(), props.minDelay(), props.jitter())
                    );
                })
                .collect(
                    Collectors.toMap(AbstractMap.SimpleEntry::getKey, AbstractMap.SimpleEntry::getValue)
                )
        );
    }

    @Bean
    RetryServiceFactory retryServiceFactory(RetryConfigurations retryConfigs) {
        return new RetryServiceFactory(retryConfigs);
    }

    @Bean("fileRetry")
    @Scope("prototype")
    RetryService otpRetryService(RetryServiceFactory retryServiceFactory) {
        return retryServiceFactory.create("file");
    }
}
