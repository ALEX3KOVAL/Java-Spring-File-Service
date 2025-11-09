package ru.alex3koval.fileService.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties("app")
public record AppEnvironment(
    Map<String, RetryProps> retry,
    S3Props s3
) {
    public record RetryProps(
        short maxAttempts,
        long minDelay,
        float jitter
    ) {
    }

    public record S3Props(
        String login,
        String password,
        Map<String, S3HostProps> hostProps,

    ) {
        public record S3HostProps(
            String host,
            String region,
            String bucket,
            String bucketUrl,
            long duration,
            String pathToFolder
        ) {
        }
    }
}
