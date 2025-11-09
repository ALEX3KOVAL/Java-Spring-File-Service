package ru.alex3koval.fileService.configuration.di.domainModule;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.alex3koval.fileService.appImpl.model.S3Configurations;
import ru.alex3koval.fileService.appImpl.service.FileStorageFacadeImpl;
import ru.alex3koval.fileService.domain.service.FileStorageFacade;
import ru.alex3koval.fileService.domain.vo.Bucket;
import software.amazon.awssdk.services.s3.S3Client;

@Configuration
public class DomainServiceConfiguration {
    @Bean
    FileStorageFacade fileStorageFacade(
        @Qualifier("publicS3Client") S3Client publicClient,
        @Qualifier("privateS3Client") S3Client privateClient,
        S3Configurations s3Configurations
    ) {
        return new FileStorageFacadeImpl(
            s3Configurations.getConfig(Bucket.PUBLIC),
            s3Configurations.getConfig(Bucket.PRIVATE),
            publicClient,
            privateClient
        );
    }
}
