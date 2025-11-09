package ru.alex3koval.fileService.appImpl.command.factory;

import ru.alex3koval.fileService.domain.command.Command;

public interface CommandFactory<COMMAND extends Command<?>, COMMAND_DTO> {
    COMMAND create(COMMAND_DTO dto);
}
