package ru.alex3koval.fileService.storage.converter.bucket;

import lombok.NonNull;
import org.springframework.core.convert.ConversionFailedException;
import org.springframework.core.convert.TypeDescriptor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import ru.alex3koval.fileService.domain.vo.Bucket;

@ReadingConverter
public class ReadingBucketConverter implements Converter<Short, Bucket> {
    @Override
    public Bucket convert(@NonNull Short source) {
        return Bucket
            .of(source)
            .orElseThrow(() ->
                new ConversionFailedException(
                    TypeDescriptor.valueOf(Short.class),
                    TypeDescriptor.valueOf(Bucket.class),
                    source,
                    new IllegalArgumentException(
                        String.format(
                            "Не удалось провести конвертацию Short в %s",
                            Bucket.class.getCanonicalName()
                        )
                    )
                )
            );
    }
}
