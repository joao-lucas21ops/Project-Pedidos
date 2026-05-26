-- Clientes
INSERT INTO TB_CLIENT (id, name, cpf, email, telefone, ativo) VALUES (1, 'João Silva', '123.456.789-00', 'joao@email.com', '18999990001', true);
INSERT INTO TB_CLIENT (id, name, cpf, email, telefone, ativo) VALUES (2, 'Maria Souza', '987.654.321-00', 'maria@email.com', '18999990002', true);
INSERT INTO TB_CLIENT (id, name, cpf, email, telefone, ativo) VALUES (3, 'Carlos Pereira', '111.222.333-44', 'carlos@email.com', '18999990003', true);
INSERT INTO TB_CLIENT (id, name, cpf, email, telefone, ativo) VALUES (4, 'Ana Oliveira', '555.666.777-88', 'ana@email.com', '18999990004', true);
INSERT INTO TB_CLIENT (id, name, cpf, email, telefone, ativo) VALUES (5, 'Pedro Santos', '999.888.777-66', 'pedro@email.com', '18999990005', false);

-- Produtos
INSERT INTO TB_PRODUCT (id, name, price, estoque, ativo) VALUES (1, 'Notebook', 3500.00, 10, true);
INSERT INTO TB_PRODUCT (id, name, price, estoque, ativo) VALUES (2, 'Mouse', 50.00, 100, true);
INSERT INTO TB_PRODUCT (id, name, price, estoque, ativo) VALUES (3, 'Teclado', 120.00, 50, true);
INSERT INTO TB_PRODUCT (id, name, price, estoque, ativo) VALUES (4, 'Monitor', 800.00, 20, true);
INSERT INTO TB_PRODUCT (id, name, price, estoque, ativo) VALUES (5, 'Impressora', 600.00, 5, true);
INSERT INTO TB_PRODUCT (id, name, price, estoque, ativo) VALUES (6, 'Cadeira Gamer', 900.00, 2, true);
INSERT INTO TB_PRODUCT (id, name, price, estoque, ativo) VALUES (7, 'Headset', 250.00, 15, true);
INSERT INTO TB_PRODUCT (id, name, price, estoque, ativo) VALUES (8, 'HD Externo', 300.00, 8, true);
INSERT INTO TB_PRODUCT (id, name, price, estoque, ativo) VALUES (9, 'Pendrive', 40.00, 200, true);
INSERT INTO TB_PRODUCT (id, name, price, estoque, ativo) VALUES (10, 'Smartphone', 2500.00, 12, true);

-- Orders
INSERT INTO TB_ORDERS (id, cliente_id, valor_total, status, data_criacao) VALUES (1, 1, 3550.00, 'OPEN', CURRENT_TIMESTAMP);
INSERT INTO TB_ORDERS (id, cliente_id, valor_total, status, data_criacao) VALUES (2, 2, 800.00, 'PROCESSING', CURRENT_TIMESTAMP);
INSERT INTO TB_ORDERS (id, cliente_id, valor_total, status, data_criacao) VALUES (3, 3, 2500.00, 'DELIVERED', CURRENT_TIMESTAMP);

-- Relação Orders x Produtos (tabela intermediária do ManyToMany)
INSERT INTO ORDERS_PRODUTOS (orders_id, produtos_id) VALUES (1, 1);
INSERT INTO ORDERS_PRODUTOS (orders_id, produtos_id) VALUES (1, 2);
INSERT INTO ORDERS_PRODUTOS (orders_id, produtos_id) VALUES (2, 4);
INSERT INTO ORDERS_PRODUTOS (orders_id, produtos_id) VALUES (3, 10);
