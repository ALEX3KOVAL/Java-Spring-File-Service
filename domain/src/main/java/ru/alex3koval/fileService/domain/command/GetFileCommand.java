package ru.alex3koval.fileService.domain.command;

public interface GetFileCommand<T> extends Command<T> {
    record DTO<ID>(ID id) {
    }
}
