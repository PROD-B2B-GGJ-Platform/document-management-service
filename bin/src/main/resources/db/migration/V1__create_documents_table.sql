CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE ggj_documents (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    tenant_id UUID NOT NULL,
    name VARCHAR(255) NOT NULL,
    document_type VARCHAR(50),
    entity_type VARCHAR(50),
    entity_id UUID,
    file_path VARCHAR(500) NOT NULL,
    file_size BIGINT,
    mime_type VARCHAR(100),
    version INTEGER DEFAULT 1,
    uploaded_by UUID,
    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_doc_tenant ON ggj_documents(tenant_id);
CREATE INDEX idx_doc_entity ON ggj_documents(entity_type, entity_id);

