CREATE TABLE activities (
                            id UUID PRIMARY KEY,
                            customer_id UUID NOT NULL,
                            opportunity_id UUID,
                            title VARCHAR(150) NOT NULL,
                            description TEXT,
                            type VARCHAR(30) NOT NULL,
                            status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
                            scheduled_at TIMESTAMP WITH TIME ZONE NOT NULL,
                            completed_at TIMESTAMP WITH TIME ZONE,
                            created_at TIMESTAMP WITH TIME ZONE NOT NULL,
                            updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

                            CONSTRAINT fk_activities_customer
                                FOREIGN KEY (customer_id)
                                    REFERENCES customers (id),

                            CONSTRAINT fk_activities_opportunity
                                FOREIGN KEY (opportunity_id)
                                    REFERENCES opportunities (id),

                            CONSTRAINT chk_activities_type
                                CHECK (type IN ('CALL', 'MEETING', 'TASK', 'FOLLOW_UP')),

                            CONSTRAINT chk_activities_status
                                CHECK (status IN ('PENDING', 'COMPLETED', 'CANCELED'))
);

CREATE INDEX idx_activities_customer
    ON activities (customer_id);

CREATE INDEX idx_activities_opportunity
    ON activities (opportunity_id);

CREATE INDEX idx_activities_status
    ON activities (status);

CREATE INDEX idx_activities_scheduled_at
    ON activities (scheduled_at);