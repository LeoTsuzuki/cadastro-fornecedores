-- =========================================================
--  Sistema de Cadastro de Fornecedores e Produtos
--  Banco de dados: PostgreSQL
--  Criado por: Aluno — Projeto Faculdade
-- =========================================================

-- 1. Criar o banco (execute separadamente no psql ou pgAdmin):
--    CREATE DATABASE cadastro_fornecedores;

-- 2. Execute este script dentro do banco cadastro_fornecedores

CREATE TABLE fornecedor(
    id_for      serial,
    nome_for    character varying(50),
    cnpj_for    character varying(15),
    tel_for     character varying(13),
    data_cad_for date,
    CONSTRAINT fornecedor_pkey PRIMARY KEY (id_for)
);

CREATE TABLE produto(
    id_prod     serial,
    nome_prod   character varying(50),
    desc_prod   character varying(50),
    cod_bar_prod character varying(13),
    p_custo_prod double precision,
    p_venda_prod double precision,
    id_for      integer,
    CONSTRAINT produto_pkey PRIMARY KEY (id_prod),
    CONSTRAINT fornecedor_fk FOREIGN KEY (id_for) REFERENCES fornecedor (id_for)
);

-- Dados de exemplo (opcional)
-- INSERT INTO fornecedor (nome_for, cnpj_for, tel_for, data_cad_for)
-- VALUES ('FORNECEDOR EXEMPLO LTDA', '12.345.678/0001-99', '(11)99999-9999', CURRENT_DATE);
