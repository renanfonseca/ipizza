CREATE TABLE menu_items (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255) NOT NULL,
    category VARCHAR(30) NOT NULL,
    available BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE menu_item_variants (
    id UUID PRIMARY KEY,
    menu_item_id UUID NOT NULL REFERENCES menu_items(id) ON DELETE CASCADE,
    size_label VARCHAR(40) NOT NULL,
    price NUMERIC(10, 2) NOT NULL,
    available BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT uk_item_size UNIQUE (menu_item_id, size_label)
);

CREATE INDEX idx_menu_items_category ON menu_items(category);
CREATE INDEX idx_variants_menu_item ON menu_item_variants(menu_item_id);

-- Dados iniciais de exemplo
INSERT INTO menu_items (id, name, description, category, available) VALUES
    ('11111111-1111-1111-1111-111111111111', 'Pizza Margherita', 'Molho de tomate artesanal, mussarela, manjericão fresco e azeite', 'PIZZA', TRUE),
    ('22222222-2222-2222-2222-222222222222', 'Refrigerante Cola', 'Refrigerante gelado', 'DRINK', TRUE);

INSERT INTO menu_item_variants (id, menu_item_id, size_label, price, available) VALUES
    ('aaaa1111-1111-1111-1111-111111111111', '11111111-1111-1111-1111-111111111111', 'Média (6 fatias)', 48.90, TRUE),
    ('aaaa2222-2222-2222-2222-222222222222', '11111111-1111-1111-1111-111111111111', 'Grande (8 fatias)', 58.90, TRUE),
    ('aaaa3333-3333-3333-3333-333333333333', '11111111-1111-1111-1111-111111111111', 'Família (12 fatias)', 72.00, TRUE),
    ('bbbb1111-1111-1111-1111-111111111111', '22222222-2222-2222-2222-222222222222', 'Lata 350ml', 6.50, TRUE),
    ('bbbb2222-2222-2222-2222-222222222222', '22222222-2222-2222-2222-222222222222', 'Garrafa 2L', 14.00, TRUE);
