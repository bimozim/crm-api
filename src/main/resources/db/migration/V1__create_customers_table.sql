CREATE TABLE customers (
                           id UUID PRIMARY KEY,
                           name VARCHAR(150) NOT NULL,
                           company_name VARCHAR(150),
                           document VARCHAR(20),
                           email VARCHAR(150),
                           phone VARCHAR(20),
                           status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
                           created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
                           updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

                           CONSTRAINT uk_customers_document UNIQUE (document)
);

CREATE INDEX idx_customers_name
    ON customers (name);

CREATE INDEX idx_customers_status
    ON customers (status);