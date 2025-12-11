package com.platform.operations.document.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "ggj_documents", indexes = {
    @Index(name = "idx_doc_tenant", columnList = "tenant_id"),
    @Index(name = "idx_doc_entity", columnList = "entity_type, entity_id")
})
@EntityListeners(AuditingEntityListener.class)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "tenant_id", nullable = false)
    private UUID tenantId;

    @Column(nullable = false)
    private String name;

    @Column(name = "document_type", length = 50)
    private String documentType; // CONTRACT, RESUME, ID_PROOF, etc.

    @Column(name = "entity_type", length = 50)
    private String entityType; // EMPLOYEE, CANDIDATE, etc.

    @Column(name = "entity_id")
    private UUID entityId;

    @Column(name = "file_path", nullable = false)
    private String filePath;

    @Column(name = "file_size")
    private Long fileSize;

    @Column(name = "mime_type", length = 100)
    private String mimeType;

    @Column(name = "version")
    @Builder.Default
    private Integer version = 1;

    @Column(name = "uploaded_by")
    private UUID uploadedBy;

    @CreatedDate
    @Column(name = "uploaded_at", nullable = false, updatable = false)
    private LocalDateTime uploadedAt;
}

