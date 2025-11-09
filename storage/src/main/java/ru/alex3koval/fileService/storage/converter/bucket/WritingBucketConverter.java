package ru.alex3koval.fileService.storage.converter.bucket;

import lombok.NonNull;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;
import ru.alex3koval.fileService.domain.vo.Bucket;

@WritingConverter
public class WritingBucketConverter implements Converter<Bucket, Short> {
    @Override
    public Short convert(@NonNull Bucket source) {
        return source.getValue();
    }
}
