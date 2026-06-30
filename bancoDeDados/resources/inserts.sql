USE budega;

-- Fornecedores
INSERT INTO fornecedor (documento, nome, divisao) VALUES
('12345678000100', 'Fornecedor Alimentos Ltda', 'Alimentos'),
('22345678000100', 'Bebidas S.A.', 'Bebidas'),
('32345678000100', 'Higiene Brasil', 'Higiene'),
('42345678000100', 'Limpeza Forte', 'Limpeza'),
('52345678000100', 'Tecno Imports', 'Eletrônicos'),
('62345678000100', 'Agro Verde', 'Agrícola');

-- Funcionários
INSERT INTO funcionario (cpf, nome, funcao, divisao) VALUES
('11111111111', 'Maria Silva', 'Atendente', 'Alimentos'),
('22222222222', 'João Souza', 'Caixa', 'Bebidas'),
('33333333333', 'Ana Pereira', 'Estoquista', 'Higiene'),
('44444444444', 'Carlos Lima', 'Gerente', 'Limpeza'),
('55555555555', 'Fernanda Alves', 'Atendente', 'Eletrônicos'),
('66666666666', 'Rafael Costa', 'Caixa', 'Agrícola');

-- Clientes
INSERT INTO cliente (documento, nome) VALUES
('00000000100', 'Pedro Henrique'),
('00000000200', 'Juliana Rocha'),
('00000000300', 'Lucas Mendes'),
('00000000400', 'Carla Oliveira'),
('00000000500', 'Felipe Santos'),
('00000000600', 'Mariana Lima');

-- Produtos
INSERT INTO produto (data_de_entrada, data_de_validade, especie, nome, preco, cod_fornecedor) VALUES
('2025-08-01', '2025-12-01', 'ALIMENTO', 'Arroz 5kg', 25.90, '12345678000100'),
('2025-08-05', '2026-01-05', 'BEBIDA', 'Refrigerante Cola 2L', 8.50, '22345678000100'),
('2025-08-10', '2025-09-30', 'UTENSILIO', 'Sabonete 90g', 2.20, '32345678000100'),
('2025-08-12', '2026-02-12', 'UTENSILIO', 'Detergente 500ml', 3.40, '42345678000100'),
('2025-08-15', '2027-08-15', 'ELETRONICO', 'Fone de Ouvido', 59.90, '52345678000100'),
('2025-08-18', '2025-12-18', 'ALIMENTO', 'Saco de Ração 25kg', 89.00, '62345678000100');

-- Vendas
INSERT INTO venda (cod_cliente, cpf_funcionario) VALUES
('00000000100', '11111111111'),
('00000000200', '22222222222'),
('00000000300', '33333333333'),
('00000000400', '44444444444'),
('00000000500', '55555555555'),
('00000000600', '66666666666');

-- Produtos em vendas
INSERT INTO produto_venda (cod_venda, cod_produto) VALUES
(1, 1),
(1, 2),
(2, 2),
(3, 3),
(4, 4),
(5, 5);
