package ru.alex3koval.fileService.configuration.di.appImplModule.serialization;

import com.fasterxml.jackson.databind.module.SimpleModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SerializationConfiguration {
    @Bean("domainVoSerializationModule")
    SimpleModule domainVoSerializationModule() {
        SimpleModule module = new SimpleModule();

        /*module.addSerializer();
        module.addDeserializer();*/

        return module;
    }

    @Bean("domainEventSerializationModule")
    SimpleModule domainEventSerializationModule() {
        SimpleModule module = new SimpleModule();



        return module;
    }
}
