<div align="center">

# 🏭 Sistema de Cadastro de Fornecedores e Produtos

**Aplicação desktop para gerenciamento de fornecedores e produtos com interface gráfica Swing**

[![Java](https://img.shields.io/badge/Java-8+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-14+-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org)
[![NetBeans](https://img.shields.io/badge/NetBeans-IDE-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white)](https://netbeans.apache.org)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)

Projeto acadêmico desenvolvido durante o curso de Análise e Desenvolvimento de Sistemas.
Sistema desktop em Java com interface Swing para cadastro e gerenciamento de fornecedores e seus produtos vinculados.

</div>

---

## 📋 Funcionalidades

### Fornecedores
- ✅ **Cadastrar** fornecedor (nome, CNPJ, telefone, data de cadastro)
- 🔍 **Consultar** fornecedores por nome ou ID
- ✏️ **Alterar** dados de um fornecedor
- 🗑️ **Excluir** fornecedor

### Produtos
- ✅ **Cadastrar** produto vinculado a um fornecedor
- 🔍 **Consultar** produtos por nome, código de barras ou fornecedor
- ✏️ **Alterar** dados do produto (preço de custo, preço de venda, etc.)
- 🗑️ **Excluir** produto
- 🔗 **Relacionamento** produto ↔ fornecedor (chave estrangeira)

---

## 🛠️ Tech Stack

| Tecnologia | Versão | Uso |
|---|---|---|
| **Java** | 8+ | Linguagem principal |
| **Java Swing** | built-in | Interface gráfica (GUI) |
| **JDBC** | built-in | Comunicação com o banco de dados |
| **PostgreSQL** | 14+ | Banco de dados relacional |
| **PostgreSQL JDBC Driver** | 42.2.12 | Driver de conexão Java ↔ PostgreSQL |
| **NetBeans IDE** | 8.2+ | IDE de desenvolvimento (editor de forms) |

### Padrão de Projeto: MVC em camadas

```
View  (FornecedorVIEW / ProdutoVIEW / PrincipalVIEW)  ← Interface Swing
  ↕
CTR   (FornecedorCTR / ProdutoCTR)                     ← Controladores
  ↕
DAO   (FornecedorDAO / ProdutoDAO / ConexaoDAO)         ← Acesso ao banco
  ↕
DTO   (FornecedorDTO / ProdutoDTO)                      ← Objetos de dados
  ↕
PostgreSQL                                              ← Banco de dados
```

### Relacionamento entre entidades

```
FORNECEDOR (1) ──────────── (N) PRODUTO
  id_for (PK)                    id_prod (PK)
  nome_for                       nome_prod
  cnpj_for                       desc_prod
  tel_for                        cod_bar_prod
  data_cad_for                   p_custo_prod
                                 p_venda_prod
                                 id_for (FK)
```

---

## ⚡ Como Rodar

### Pré-requisitos

- [JDK 8+](https://www.oracle.com/java/technologies/downloads/) instalado
- [PostgreSQL 14+](https://www.postgresql.org/download/) instalado e rodando
- [NetBeans IDE](https://netbeans.apache.org/front/main/download/) (recomendado) **ou** qualquer IDE Java

### 1. Configurar o banco de dados

Abra o **pgAdmin** ou **psql** e execute:

```sql
-- Crie o banco de dados
CREATE DATABASE cadastro_fornecedores;

-- Selecione o banco e execute o script:
\c cadastro_fornecedores
\i database/schema.sql
```

Ou cole diretamente o conteúdo de `database/schema.sql`.

> ⚠️ **Importante:** execute o CREATE TABLE da tabela `fornecedor` **antes** de `produto`, pois `produto` tem uma FK que referencia `fornecedor`.

### 2. Configurar a conexão

Edite `src/br/com/cadastro_fornecedores/dao/ConexaoDAO.java`:

```java
String dsn   = "cadastro_fornecedores"; // nome do banco
String user  = "postgres";               // seu usuário PostgreSQL
String senha = "sua_senha_aqui";         // sua senha PostgreSQL
```

### 3. Abrir no NetBeans

1. `File` → `Open Project`
2. Selecione a pasta raiz do projeto
3. Clique com botão direito no projeto → `Properties` → `Libraries`
4. Adicione `lib/postgresql-42.2.12.jar` em `Compile-time Libraries`
5. Pressione **F6** para rodar

### 4. Abrir em outra IDE (IntelliJ / Eclipse)

1. Importe como projeto Java comum
2. Adicione `lib/postgresql-42.2.12.jar` ao classpath
3. Execute `PrincipalVIEW.java` como ponto de entrada

---

## 🗂️ Estrutura do Projeto

```
cadastro-fornecedores/
│
├── 📁 src/br/com/cadastro_fornecedores/
│   ├── 📁 ctr/
│   │   ├── FornecedorCTR.java     # Controlador de fornecedor
│   │   └── ProdutoCTR.java        # Controlador de produto
│   ├── 📁 dao/
│   │   ├── ConexaoDAO.java        # Gerencia a conexão JDBC
│   │   ├── FornecedorDAO.java     # CRUD de fornecedor no banco
│   │   └── ProdutoDAO.java        # CRUD de produto no banco
│   ├── 📁 dto/
│   │   ├── FornecedorDTO.java     # Objeto de dados do fornecedor
│   │   └── ProdutoDTO.java        # Objeto de dados do produto
│   └── 📁 view/
│       ├── FornecedorVIEW.java    # Tela de fornecedores
│       ├── FornecedorVIEW.form    # Layout Swing (NetBeans GUI Builder)
│       ├── ProdutoVIEW.java       # Tela de produtos
│       ├── ProdutoVIEW.form
│       ├── PrincipalVIEW.java     # Tela principal / menu
│       ├── PrincipalVIEW.form
│       └── imagens/               # Ícones dos botões
│
├── 📁 database/
│   └── schema.sql                 # Script de criação das tabelas
│
├── 📁 lib/
│   └── postgresql-42.2.12.jar    # Driver JDBC PostgreSQL
│
├── 📁 docs/
├── .gitignore
└── README.md
```

---

## 🗃️ Banco de Dados

### Tabela `fornecedor`

| Coluna | Tipo | Descrição |
|---|---|---|
| `id_for` | serial (PK) | ID auto-incremento |
| `nome_for` | varchar(50) | Razão social |
| `cnpj_for` | varchar(15) | CNPJ |
| `tel_for` | varchar(13) | Telefone |
| `data_cad_for` | date | Data de cadastro |

### Tabela `produto`

| Coluna | Tipo | Descrição |
|---|---|---|
| `id_prod` | serial (PK) | ID auto-incremento |
| `nome_prod` | varchar(50) | Nome do produto |
| `desc_prod` | varchar(50) | Descrição |
| `cod_bar_prod` | varchar(13) | Código de barras (EAN-13) |
| `p_custo_prod` | double | Preço de custo |
| `p_venda_prod` | double | Preço de venda |
| `id_for` | integer (FK) | Fornecedor vinculado |

---

## 🛠️ Solução de Problemas

**Erro de conexão com o banco**
→ Verifique se o PostgreSQL está rodando e se usuário/senha em `ConexaoDAO.java` estão corretos

**`ClassNotFoundException: org.postgresql.Driver`**
→ O JAR do driver não está no classpath. Adicione `lib/postgresql-42.2.12.jar` às bibliotecas do projeto

**Erro ao cadastrar produto — violação de FK**
→ Certifique-se de que o fornecedor selecionado existe antes de cadastrar o produto

**Formulário (.form) não abre corretamente**
→ Use o NetBeans IDE — o arquivo `.form` é exclusivo do GUI Builder do NetBeans

---

## 📄 Licença

MIT — projeto acadêmico de livre uso educacional.
