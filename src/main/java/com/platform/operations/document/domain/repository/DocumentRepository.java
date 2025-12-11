package com.platform.operations.document.domain.repository;

import com.platform.operations.document.domain.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DocumentRepository extends JpaRepository<Document, UUID> {

    List<Document> findByTenantIdAndEntityTypeAndEntityId(UUID tenantId, String entityType, UUID entityId);
}

