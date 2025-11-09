package ru.alex3koval.fileService.storage.converter.contentType;

import lombok.NonNull;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;
import ru.alex3koval.fileService.domain.vo.ContentType;

@WritingConverter
public class WritingContentTypeConverter implements Converter<ContentType, String> {
    @Override
    public String convert(@NonNull ContentType source) {
        return source.getValue();
    }
}
