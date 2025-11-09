package ru.alex3koval.fileService.storage.converter.contentType;

import lombok.NonNull;
import org.springframework.core.convert.ConversionFailedException;
import org.springframework.core.convert.TypeDescriptor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import ru.alex3koval.fileService.domain.vo.ContentType;

@ReadingConverter
public class ReadingContentTypeConverter implements Converter<String, ContentType> {
    @Override
    public ContentType convert(@NonNull String source) {
        return ContentType
            .of(source)
            .orElseThrow(() ->
                new ConversionFailedException(
                    TypeDescriptor.valueOf(String.class),
                    TypeDescriptor.valueOf(ContentType.class),
                    source,
                    new IllegalArgumentException(
                        String.format(
                            "Не удалось провести конвертацию String в %s",
                            ContentType.class.getCanonicalName()
                        )
                    )
                )
            );
    }
}
