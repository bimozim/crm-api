-- Dados inteiramente fictícios para a demonstração pública do CRM.
INSERT INTO customers (id, name, company_name, document, email, phone, status)
VALUES
    ('10000000-0000-0000-0000-000000000001', 'Mariana Costa', 'Horizonte Saúde', 'DEMO-001', 'mariana@example.com', '67990000001', 'ACTIVE'),
    ('10000000-0000-0000-0000-000000000002', 'Rafael Martins', 'Atlas Serviços', 'DEMO-002', 'rafael@example.com', '67990000002', 'ACTIVE'),
    ('10000000-0000-0000-0000-000000000003', 'Camila Ferreira', 'Norte Consultoria', 'DEMO-003', 'camila@example.com', '67990000003', 'ACTIVE'),
    ('10000000-0000-0000-0000-000000000004', 'Lucas Almeida', 'Ponto Certo Comércio', 'DEMO-004', 'lucas@example.com', '67990000004', 'INACTIVE')
ON CONFLICT (id) DO NOTHING;

INSERT INTO opportunities (id, customer_id, title, value, stage, expected_close_date, notes)
VALUES
    ('20000000-0000-0000-0000-000000000001', '10000000-0000-0000-0000-000000000001', 'Plano empresarial Horizonte', 16490.00, 'NEGOTIATION', CURRENT_DATE + 12, 'Demonstração comercial'),
    ('20000000-0000-0000-0000-000000000002', '10000000-0000-0000-0000-000000000002', 'Proposta para equipe Atlas', 8900.00, 'PROPOSAL', CURRENT_DATE + 18, 'Demonstração comercial'),
    ('20000000-0000-0000-0000-000000000003', '10000000-0000-0000-0000-000000000003', 'Adesão Norte Consultoria', 5200.00, 'LEAD', CURRENT_DATE + 25, 'Demonstração comercial'),
    ('20000000-0000-0000-0000-000000000004', '10000000-0000-0000-0000-000000000001', 'Expansão de cobertura', 7200.00, 'WON', CURRENT_DATE - 5, 'Demonstração comercial')
ON CONFLICT (id) DO NOTHING;

INSERT INTO activities (
    id, customer_id, opportunity_id, title, description, type, status,
    scheduled_at, completed_at, created_at, updated_at, has_time
)
VALUES
    ('30000000-0000-0000-0000-000000000001', '10000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000001', 'Retorno sobre a proposta', 'Confirmar a decisão do cliente', 'FOLLOW_UP', 'PENDING', CURRENT_TIMESTAMP + INTERVAL '1 day', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, TRUE),
    ('30000000-0000-0000-0000-000000000002', '10000000-0000-0000-0000-000000000002', '20000000-0000-0000-0000-000000000002', 'Reunião de apresentação', 'Apresentar condições comerciais', 'MEETING', 'PENDING', CURRENT_TIMESTAMP + INTERVAL '3 days', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, TRUE),
    ('30000000-0000-0000-0000-000000000003', '10000000-0000-0000-0000-000000000001', '20000000-0000-0000-0000-000000000004', 'Registrar fechamento', NULL, 'TASK', 'COMPLETED', CURRENT_TIMESTAMP - INTERVAL '5 days', CURRENT_TIMESTAMP - INTERVAL '5 days', CURRENT_TIMESTAMP - INTERVAL '6 days', CURRENT_TIMESTAMP - INTERVAL '5 days', FALSE)
ON CONFLICT (id) DO NOTHING;
