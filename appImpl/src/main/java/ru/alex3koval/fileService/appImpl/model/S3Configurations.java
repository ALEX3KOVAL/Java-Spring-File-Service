package ru.alex3koval.fileService.appImpl.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import ru.alex3koval.fileService.domain.vo.Bucket;

import java.util.Map;

@RequiredArgsConstructor
public class S3Configurations {
    @Getter
    private final String login;
    @Getter
    private final String password;
    private final Map<String, HostProps> hostProps;

    public record HostProps(
        String host,
        String region,
        String bucket,
        String bucketUrl,
        long duration,
        String pathToFolder
    ) {
    }

    @Getter
    public static class Props {
        private final String login;
        private final String password;
        private final HostProps hostProps;

        private Props(
            String login,
            String password,
            HostProps hostProps
        ) {
            this.login = login;
            this.password = password;
            this.hostProps = hostProps;
        }
    }

    public Props getConfig(Bucket bucket) {
        return new Props(
            login,
            password,
            hostProps.get(bucket.name())
        );
    }
}
