package ru.alex3koval.fileService.configuration.di;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import ru.alex3koval.eventingImpl.EventingConfiguration;
import ru.alex3koval.fileService.configuration.di.appImplModule.serialization.AppImplModuleConfiguration;
import ru.alex3koval.fileService.configuration.di.domainModule.DomainModuleConfiguration;
import ru.alex3koval.fileService.storage.StorageModuleConfiguration;

@Configuration
@Import({
    DomainModuleConfiguration.class,
    AppImplModuleConfiguration.class,
    StorageModuleConfiguration.class,
    EventingConfiguration.class,
    TypeDependentConfiguration.class
})
public class AppCommonConfiguration {
}
