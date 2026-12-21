# MediaCatalog

Catálogo web de livros, filmes e séries desenvolvido por **Lucas Calabresi** como Projeto Integrador do curso de Ciência da Computação.

O MediaCatalog permite organizar uma coleção de mídias com operações CRUD e pesquisa por título, utilizando Java, Servlets, JSP, JSTL, JDBC e PostgreSQL.

![Interface do MediaCatalog](docs/screenshots/catalogo.png)

## Funcionalidades

- Cadastro, listagem, visualização, edição e exclusão de mídias.
- Pesquisa parcial por título, sem distinção entre maiúsculas e minúsculas.
- Classificação em livros, filmes e séries.
- Interface responsiva com tema escuro e páginas de erro personalizadas.
- Persistência de dados em PostgreSQL.

## Vibe Coding e aprendizado

Este projeto foi desenvolvido com a abordagem **Vibe Coding**, utilizando o ChatGPT como ferramenta de apoio à geração e revisão de código, configuração do ambiente, resolução de problemas e documentação. O desenvolvimento foi conduzido de forma iterativa, com execução e validação manual das funcionalidades pelo estudante. O objetivo foi aprender a integrar Java, desenvolvimento web, banco de dados e práticas de segurança em uma aplicação funcional.

## Tecnologias

Java 21 · Apache Tomcat 9 · Servlet 4.0 · JSP · JSTL · JDBC · PostgreSQL 16 · HTML · CSS · Eclipse IDE


## Requisitos

- JDK 21, Eclipse IDE com ferramentas Web (WTP), Apache Tomcat 9 (Servlet 4.0 / javax.servlet).
- PostgreSQL 16, porta 5432. As bibliotecas JDBC e JSTL estão em `src/main/webapp/WEB-INF/lib`.

## Instalação

1. Em uma instalação nova, no Linux, execute na raiz do projeto:

   ```bash
   sudo -u postgres psql -f database/setup.sql
   psql -h localhost -U catalogo_user -d catalogo_midia -f database/schema.sql
   psql -h localhost -U catalogo_user -d catalogo_midia -f database/dados_exemplo.sql
   ```

   O primeiro script solicita uma senha interativamente. O último é opcional; não repita os scripts em um banco já configurado. Em outros sistemas, use o psql com uma conta administradora para o primeiro script.
2. No Eclipse, importe a pasta via File > Import > General > Existing Projects into Workspace. Configure JDK 21 e o runtime Apache Tomcat v9.0 em Targeted Runtimes.
3. Na configuração de execução do servidor Tomcat (Servers > Open launch configuration > Environment), adicione `CATALOGO_DB_PASSWORD` com a senha escolhida. Não publique essa configuração.
4. Adicione o projeto ao servidor e inicie-o. Acesse http://localhost:8080/CatalogoMidia/midias .

## Uso

Cadastre uma mídia, consulte a lista, pesquise por título, visualize detalhes, edite ou exclua registros. Título e tipo são obrigatórios.

## Arquitetura

`controller` recebe requisições, `service` valida dados, `dao` realiza operações SQL, `model` representa a mídia, `util` abre conexões e `filter` protege operações POST contra CSRF. As JSPs ficam em WEB-INF/views.

## Segurança e limites

Consultas parametrizadas, escape HTML com JSTL, validação no servidor, token CSRF e páginas de erro personalizadas. Aplicação acadêmica local, sem autenticação ou autorização; não destinada à exposição pública.

## Diagnóstico

HTTP 500: confira PostgreSQL, credenciais, variável de ambiente e logs do Tomcat. HTTP 404: confira o contexto e a publicação do projeto. Não use Tomcat 10+ sem migrar as APIs javax.servlet.

## Capturas de tela

### Detalhes de uma mídia

![Detalhes de Interestelar](docs/screenshots/detalhes.png)

### Tratamento de erro 404

![Página personalizada de erro](docs/screenshots/erro-404.png)

## Estrutura

```text
MediaCatalog/
├── database/          # Scripts SQL
├── docs/screenshots/  # Capturas da aplicação
├── src/main/java/     # Classes Java organizadas em camadas
├── src/main/webapp/   # JSP, CSS e bibliotecas
├── .gitignore
└── README.md
```

## Autor

Lucas Calabresi — estudante de Ciência da Computação.
