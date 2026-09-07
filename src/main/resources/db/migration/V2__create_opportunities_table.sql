CREATE TABLE opportunities (
                               id UUID PRIMARY KEY,
                               customer_id UUID NOT NULL,
                               title VARCHAR(150) NOT NULL,
                               value NUMERIC(15, 2) NOT NULL DEFAULT 0,
                               stage VARCHAR(30) NOT NULL DEFAULT 'LEAD',
                               expected_close_date DATE,
                               notes TEXT,
                               created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
                               updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

                               CONSTRAINT fk_opportunities_customer
                                   FOREIGN KEY (customer_id)
                                       REFERENCES customers (id)
                                       ON DELETE RESTRICT,

                               CONSTRAINT ck_opportunities_value
                                   CHECK (value >= 0),

                               CONSTRAINT ck_opportunities_stage
                                   CHECK (
                                       stage IN (
                                                 'LEAD',
                                                 'CONTACTED',
                                                 'PROPOSAL',
                                                 'NEGOTIATION',
                                                 'WON',
                                                 'LOST'
                                           )
                                       )
);

CREATE INDEX idx_opportunities_customer
    ON opportunities (customer_id);

CREATE INDEX idx_opportunities_stage
    ON opportunities (stage);

CREATE INDEX idx_opportunities_created_at
    ON opportunities (created_at);