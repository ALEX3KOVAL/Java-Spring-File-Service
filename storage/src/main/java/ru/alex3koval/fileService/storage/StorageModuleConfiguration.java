package ru.alex3koval.fileService.storage;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.r2dbc.convert.R2dbcCustomConversions;
import org.springframework.data.r2dbc.dialect.PostgresDialect;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;
import ru.alex3koval.fileService.storage.converter.bucket.ReadingBucketConverter;
import ru.alex3koval.fileService.storage.converter.bucket.WritingBucketConverter;
import ru.alex3koval.fileService.storage.converter.contentType.ReadingContentTypeConverter;
import ru.alex3koval.fileService.storage.converter.contentType.WritingContentTypeConverter;
import ru.alex3koval.fileService.storage.converter.eventStatus.ReadingEventStatusConverter;
import ru.alex3koval.fileService.storage.converter.eventStatus.WritingEventStatusConverter;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableR2dbcRepositories("ru.alex3koval.fileService.storage.repository.orm")
@EntityScan("ru.alex3koval.fileService.storage.entity")
public class StorageModuleConfiguration {
    @Bean
    public R2dbcCustomConversions r2dbcCustomConversions() {
        List<Converter<?, ?>> converters = Arrays.asList(
            new WritingBucketConverter(),
            new ReadingBucketConverter(),

            new WritingContentTypeConverter(),
            new ReadingContentTypeConverter(),

            new WritingEventStatusConverter(),
            new ReadingEventStatusConverter()
        );

        return R2dbcCustomConversions.of(PostgresDialect.INSTANCE, converters);
    }
}
