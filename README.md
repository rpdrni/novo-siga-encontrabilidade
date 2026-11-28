# NOVO SIGA

Sistema web acadêmico com **loja da atlética**, desenvolvido para a Fatec Jales como projeto da disciplina **Projeto de Encontrabilidade** (curso de Tecnologia em Sistemas para Internet).

A administração gerencia alunos, professores, cursos, disciplinas, produtos e pedidos. Qualquer pessoa pode criar uma conta, procurar produtos da atlética, montar um carrinho e fazer um pedido (a venda não é efetivada; o pedido fica registrado para consulta e confirmação).

## Integrantes

- Raissa Mara Gomes Pedrini

## Tecnologias utilizadas

| Camada | Tecnologia |
|---|---|
| Linguagem | Java 17 |
| Framework | Spring Boot 4.1 (Web MVC, Data JPA, Security) |
| Interface | Thymeleaf, HTML e CSS (sem framework de CSS) |
| Banco de dados | PostgreSQL |
| Build | Maven (Maven Wrapper incluído) |
| Outras | Lombok, OpenHTMLtoPDF (relatório em PDF) |

## Funcionalidades

- **Visitante:** página institucional da Fatec Jales (`/novosiga`), login e cadastro.
- **Usuário logado:** loja da atlética, carrinho de compras e lista dos próprios pedidos (com opção de cancelar pedido em andamento).
- **Administrador:** gestão de alunos, professores, cursos, disciplinas e produtos, relatório de alunos por curso (com PDF) e lista de pedidos de todos os usuários, com confirmação.

## Recursos de encontrabilidade

### 1. Campo de pesquisa (com sugestões de busca)

Na loja (`/loja`), o campo de pesquisa procura o termo digitado na **descrição** e no **modelo** dos produtos, sem diferenciar maiúsculas de minúsculas. Enquanto a pessoa digita, o navegador exibe **sugestões** com os nomes dos produtos cadastrados (elemento `<datalist>`, alimentado pelo banco). A busca é enviada por GET, então a URL do resultado pode ser compartilhada, por exemplo `/loja?q=camisa`.

Onde está no código: `LojaController`, `ProdutoService.buscar` e a consulta `@Query` em `ProdutoRepository`; a página é `templates/loja/listarLoja.html`.

### 2. Filtros de pesquisa

Ao lado da busca, a loja oferece **filtro por marca** (a lista de marcas é montada a partir dos produtos cadastrados) e **ordenação** por nome (A–Z), menor preço ou maior preço. Busca, marca e ordenação funcionam em conjunto e são **mantidas** depois de adicionar um produto ao carrinho. As listas de gestão (alunos, professores, cursos, disciplinas e produtos) também têm busca e filtros.

Onde está no código: parâmetros `marca` e `sort` em `LojaController`, o filtro na mesma consulta de `ProdutoRepository` e o formulário de busca em `listarLoja.html`.

### Recursos complementares

- **Menu de navegação** padronizado em todas as páginas, com opções diferentes para visitante, usuário e administrador.
- **Breadcrumb** (migalhas de pão) em todas as páginas internas.
- **Acessibilidade:** textos alternativos nas imagens, `label` nos campos de formulário e de busca, títulos organizados e link "Pular para o conteúdo" para navegação por teclado.

## Como executar

### Pré-requisitos

- JDK 17 ou superior
- PostgreSQL (versão 14 ou superior) em execução na porta 5432
- Git

### Passo a passo

1. **Clone o repositório**

   ```bash
   git clone https://github.com/rpdrni/novo-siga-encontrabilidade.git
   cd novo-siga-encontrabilidade
   ```

2. **Crie o banco de dados** (no `psql` ou no pgAdmin):

   ```sql
   CREATE DATABASE novosiga_db;
   ```

3. **Confira a conexão** em `src/main/resources/application.properties`. Por padrão, o projeto usa o usuário `postgres` e a senha `123456`. Se o seu PostgreSQL usa outra senha, altere a linha `spring.datasource.password`. As tabelas são criadas automaticamente na primeira execução.

4. **Execute a aplicação**

   ```bash
   ./mvnw spring-boot:run
   ```

   No Windows (CMD ou PowerShell): `mvnw.cmd spring-boot:run`

5. **Acesse** [http://localhost:8080/novosiga](http://localhost:8080/novosiga).

### Criando o primeiro administrador

O cadastro público cria apenas usuários comuns. Para ter um administrador:

1. Em `/usuarios/criar`, crie uma conta normalmente.
2. Promova a conta no banco (troque `seu_login` pelo login escolhido):

   ```sql
   UPDATE usuario SET role = 'ROLE_ADMIN' WHERE login_usuario = 'seu_login';
   ```

3. Saia e entre de novo com essa conta. Você será levado ao painel do administrador.

## Como testar os recursos de encontrabilidade

1. Entre como administrador e, em **Produtos**, cadastre alguns produtos com marcas diferentes (a foto é opcional).
2. Crie uma segunda conta (usuário comum) e entre com ela. Você será levado à loja.
3. **Pesquisa:** digite parte do nome ou do modelo de um produto e observe as sugestões; clique em **Buscar**.
4. **Filtros:** escolha uma marca e uma ordenação, combine com um termo de busca e confira o resultado.
5. Adicione um produto ao carrinho e confirme que a busca e os filtros continuam aplicados.

## Perfis de acesso

| Perfil | Rotas principais |
|---|---|
| Visitante | `/novosiga`, `/login`, `/usuarios/criar` |
| Usuário | `/loja`, `/carrinho`, `/meus-pedidos` |
| Administrador | `/home`, `/alunos`, `/professores`, `/cursos`, `/disciplinas`, `/produtos`, `/pedidos`, `/relatorios` |

## Estrutura do projeto

```text
src/main/java/com/novosiga/novosiga/
├── controller/   # rotas e telas
├── service/      # regras de negócio (carrinho, busca)
├── repository/   # consultas ao banco (JPA)
├── model/        # entidades
└── security/     # login e perfis
src/main/resources/
├── templates/    # páginas Thymeleaf
└── static/css/   # estilos
```
