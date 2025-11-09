package ru.alex3koval.fileService.storage.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import ru.alex3koval.fileService.domain.vo.Bucket;
import ru.alex3koval.fileService.domain.vo.ContentType;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Table("file")
@Getter
@NoArgsConstructor
public class File<ID> {
    public File(
        String filename,
        ContentType contentType,
        Bucket bucket,
        LocalDate expiredAt,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {
        this.filename = filename;
        this.contentType = contentType;
        this.bucket = bucket;
        this.expiredAt = expiredAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Id
    private ID id;
    @Column("filename")
    private String filename;
    @Column("content_type")
    private ContentType contentType;
    @Column("bucket")
    private Bucket bucket;
    @Column("expired_at")
    LocalDate expiredAt;
    @Column("created_at")
    LocalDateTime createdAt;
    @Column("updated_at")
    LocalDateTime updatedAt;
}
