CREATE TABLE audit_logs
(
    id UUID PRIMARY KEY,

    action VARCHAR(100) NOT NULL,

    performed_by VARCHAR(255),

    target_id VARCHAR(255),

    target_type VARCHAR(100),

    details TEXT,

    timestamp TIMESTAMP NOT NULL
);