
<%@ page contentType="text/html;charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="pt-BR">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>MediaCatalog | Minha coleção</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

    <header class="header">

        <div class="header-content">

            <div class="logo">&#127916;</div>

            <div class="brand">
                <h1>MediaCatalog</h1>
                <p>Seu universo de entretenimento</p>
            </div>

        </div>

    </header>

    <main class="container">

        <section class="page-title">

            <h2>Minha coleção</h2>

            <p>
                Organize seus livros, filmes e séries
                em um só lugar.
            </p>

        </section>

        <!-- Barra de pesquisa -->
        <div class="toolbar">

            <form class="search-form"
                  action="${pageContext.request.contextPath}/midias"
                  method="get">

                <input type="text"
                       class="search-input"
                       id="busca"
                       name="busca"
                       maxlength="200"
                       aria-label="Pesquisar por título"
                       placeholder="Pesquisar por título..."
                       value="<c:out value='${busca}'/>">

                <button type="submit"
                        class="btn btn-primary">

                    Pesquisar

                </button>

                <a class="btn btn-secondary"
                   href="${pageContext.request.contextPath}/midias">

                    Limpar

                </a>

            </form>

            <a class="btn btn-primary"
               href="${pageContext.request.contextPath}/midias?acao=novo">

                + Nova mídia

            </a>

        </div>

        <!-- Tabela de mídias -->
        <div class="table-container"
             role="region"
             aria-label="Tabela de mídias"
             tabindex="0">

            <table class="media-table">

                <thead>

                    <tr>
                        <th scope="col">ID</th>
                        <th scope="col">Título</th>
                        <th scope="col">Autor/Diretor</th>
                        <th scope="col">Ano</th>
                        <th scope="col">Gênero</th>
                        <th scope="col">Tipo</th>
                        <th scope="col">Ações</th>
                    </tr>

                </thead>

                <tbody>

                    <c:forEach var="item" items="${itens}">

                        <tr>

                            <td class="media-id">
                                <c:out value="${item.id}"/>
                            </td>

                            <td class="media-title">
                                <c:out value="${item.titulo}"/>
                            </td>

                            <td>
                                <c:out value="${item.autorDiretor}"/>
                            </td>

                            <td>
                                <c:out value="${item.anoLancamento}"/>
                            </td>

                            <td>
                                <c:out value="${item.genero}"/>
                            </td>

                            <td>

                                <span class="badge badge-<c:out value='${item.tipoMidia}'/>">

                                    <c:out value="${item.tipoMidia}"/>

                                </span>

                            </td>

                            <td>

                                <div class="actions">

                                    <a class="btn btn-small btn-view"
                                       href="${pageContext.request.contextPath}/midias?acao=detalhes&amp;id=${item.id}">

                                        Visualizar

                                    </a>

                                    <a class="btn btn-small btn-edit"
                                       href="${pageContext.request.contextPath}/midias?acao=editar&amp;id=${item.id}">

                                        Editar

                                    </a>

                                    <!-- Formulário de exclusão -->
                                    <form class="inline-form"
                                          action="${pageContext.request.contextPath}/midias"
                                          method="post"
                                          onsubmit="return confirm('Tem certeza que deseja excluir esta mídia?');">

                                        <!-- Token de segurança -->
                                        <input type="hidden"
                                               name="csrfToken"
                                               value="<c:out value='${sessionScope.csrfToken}'/>">

                                        <input type="hidden"
                                               name="acao"
                                               value="excluir">

                                        <input type="hidden"
                                               name="id"
                                               value="${item.id}">

                                        <button type="submit"
                                                class="btn btn-small btn-danger">

                                            Excluir

                                        </button>

                                    </form>

                                </div>

                            </td>

                        </tr>

                    </c:forEach>

                    <c:if test="${empty itens}">

                        <tr>

                            <td colspan="7"
                                class="empty-message">

                                Nenhuma mídia encontrada.

                            </td>

                        </tr>

                    </c:if>

                </tbody>

            </table>

        </div>

    </main>

    <footer class="footer">

        <p>MediaCatalog &bull; Projeto Integrador</p>

    </footer>

</body>

</html>
