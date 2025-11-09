package ru.alex3koval.fileService.domain.command;

import java.io.InputStream;

public interface UploadFileCommand<T> extends Command<T> {
    public record DTO(
        String filename,
        InputStream fileBytes
    ) {
    }
}
