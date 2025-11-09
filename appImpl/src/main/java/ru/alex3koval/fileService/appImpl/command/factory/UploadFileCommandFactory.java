package ru.alex3koval.fileService.appImpl.command.factory;

import ru.alex3koval.fileService.domain.command.Command;
import ru.alex3koval.fileService.domain.command.UploadFileCommand;

public class UploadFileCommandFactory<ID> implements CommandFactory<UploadFileCommand<ID>, UploadFileCommand.DTO> {
    @Override
    public Command<?> create(Object o) {
        return null;
    }
}
