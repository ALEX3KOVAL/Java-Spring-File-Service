package ru.alex3koval.fileService.configuration.di.appImplModule.client;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.alex3koval.fileService.appImpl.model.S3Configurations;
import ru.alex3koval.fileService.domain.vo.Bucket;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;

import java.net.URI;
import java.net.URISyntaxException;

@Configuration
public class S3ClientConfiguration {
    @Bean
    AwsCredentialsProvider awsCredentials(
        S3Configurations s3Configurations
    ) {
        return StaticCredentialsProvider.create(
            AwsBasicCredentials.create(
                s3Configurations.getLogin(),
                s3Configurations.getPassword()
            )
        );
    }

    @Bean("privateS3Client")
    S3Client privateS3Client(
        S3Configurations s3Configurations,
        AwsCredentialsProvider awsCredentialsProvider
    ) throws URISyntaxException {
        return buildS3Client(
            s3Configurations.getConfig(Bucket.PRIVATE),
            awsCredentialsProvider
        );
    }

    @Bean("publicS3Client")
    S3Client publicS3Client(
        S3Configurations s3Configurations,
        AwsCredentialsProvider awsCredentialsProvider
    ) throws URISyntaxException {
        return buildS3Client(
            s3Configurations.getConfig(Bucket.PUBLIC),
            awsCredentialsProvider
        );
    }

    private S3Client buildS3Client(
        S3Configurations.Props props,
        AwsCredentialsProvider awsCredentialsProvider
    ) throws URISyntaxException {
        return S3Client.builder()
            .region(Region.of(props.getHostProps().region()))
            .endpointOverride(new URI(props.getHostProps().host()))
            .credentialsProvider(awsCredentialsProvider)
            .serviceConfiguration(
                S3Configuration.builder()
                    .pathStyleAccessEnabled(true)
                    .build()
            )
            .build();
    }
}
