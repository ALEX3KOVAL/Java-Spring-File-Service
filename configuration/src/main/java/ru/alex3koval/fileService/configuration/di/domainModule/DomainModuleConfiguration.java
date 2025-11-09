package ru.alex3koval.fileService.configuration.di.domainModule;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(
    DomainServiceConfiguration.class
)
public class DomainModuleConfiguration {
}
