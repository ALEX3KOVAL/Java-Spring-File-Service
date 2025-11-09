package ru.alex3koval.fileService.appImpl.service;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import ru.alex3koval.fileService.appImpl.model.S3Configurations;
import ru.alex3koval.fileService.domain.service.FileStorageFacade;
import ru.alex3koval.fileService.domain.service.dto.UploadFileDTO;
import ru.alex3koval.fileService.domain.vo.Bucket;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.ObjectCannedACL;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

@RequiredArgsConstructor
public class FileStorageFacadeImpl implements FileStorageFacade {
    private final S3Configurations.Props publicS3Props;
    private final S3Configurations.Props privateS3Props;
    private final S3Client publicClient;
    private final S3Client privateClient;

    @Override
    public Mono<Void> add(UploadFileDTO dto) {
        return switch (dto.bucket()) {
            case PUBLIC -> upload(
                publicClient,
                dto,
                publicS3Props
            );
            case PRIVATE -> upload(
                privateClient,
                dto,
                privateS3Props
            );
        };
    }

    @Override
    public String buildLink(
        Bucket bucket,
        String filename
    ) {
        return switch (bucket) {
            case PRIVATE -> getLink(
                privateS3Props.getHostProps().bucketUrl(),
                filename
            );
            case PUBLIC -> getLink(
                publicS3Props.getHostProps().bucketUrl(),
                filename
            );
        };
    }

    @Override
    public Mono<byte[]> getFile(
        Bucket bucket,
        String filename
    ) {
        GetObjectRequest request = GetObjectRequest
            .builder()
            .bucket(bucket.name())
            .key(filename)
            .build();

        S3Client client = switch (bucket) {
            case PUBLIC -> publicClient;
            case PRIVATE -> privateClient;
        };

        return Mono
            .fromCallable(() ->
                client
                    .getObject(request)
                    .readAllBytes()
            )
            .subscribeOn(Schedulers.boundedElastic());
    }

    private Mono<Void> upload(
        S3Client client,
        UploadFileDTO dto,
        S3Configurations.Props props
    ) {
        return Mono
            .fromCallable(() ->
                client.putObject(
                    PutObjectRequest.builder()
                        .bucket(props.getHostProps().bucket())
                        .contentType(dto.contentType().getValue())
                        .acl(ObjectCannedACL.PUBLIC_READ_WRITE)
                        .key(
                            String.format(
                                "%s/%s",
                                props.getHostProps().pathToFolder(),
                                dto.filename()
                            )
                        )
                        .build(),
                    RequestBody.fromBytes(dto.bytes())
                )
            )
            .then();
    }

    private String getLink(
        String bucketUrl,
        String filename
    ) {
        return String.format("%s/%s", bucketUrl, filename);
    }
}
