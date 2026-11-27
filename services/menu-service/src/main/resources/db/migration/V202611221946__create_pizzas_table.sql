CREATE TABLE pizzas (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255) NOT NULL,
    price NUMERIC(10, 2) NOT NULL,
    available BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO pizzas (id, name, description, price, available) VALUES
    ('11111111-1111-1111-1111-111111111111', 'Margherita', 'Molho de tomate artesanal, mussarela, manjericão fresco e azeite', 48.90, TRUE),
    ('22222222-2222-2222-2222-222222222222', 'Calabresa Especial', 'Calabresa fatiada, cebola roxa, mussarela e orégano', 52.00, TRUE),
    ('33333333-3333-3333-3333-333333333333', 'Quatro Queijos', 'Mussarela, provolone, parmesão e gorgonzola', 56.50, TRUE);
