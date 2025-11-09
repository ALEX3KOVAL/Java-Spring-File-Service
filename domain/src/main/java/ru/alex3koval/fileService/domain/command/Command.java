package ru.alex3koval.fileService.domain.command;

import ru.alex3koval.fileService.domain.common.exception.DomainException;

public interface Command<T> {
    T execute() throws DomainException;
}
