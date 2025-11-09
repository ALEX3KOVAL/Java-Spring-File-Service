package ru.alex3koval.fileService.server;

import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import ru.alex3koval.fileService.configuration.AppEnvironment;

@SpringBootApplication
@EnableConfigurationProperties(AppEnvironment.class)
public class FileServiceApplication {
    public static void main(String[] args) {
        new SpringApplicationBuilder(FileServiceApplication.class)
            .web(WebApplicationType.REACTIVE)
            .run(args);
    }
}
