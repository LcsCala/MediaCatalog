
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

    <title>MediaCatalog | Detalhes da mídia</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

    <!-- Cabeçalho -->
    <header class="header">

        <div class="header-content">

            <div class="logo">&#127916;</div>

            <div class="brand">
                <h1>MediaCatalog</h1>
                <p>Seu universo de entretenimento</p>
            </div>

        </div>

    </header>

    <main class="container container-small">

        <a class="back-link"
           href="${pageContext.request.contextPath}/midias">

            &larr; Voltar para o catálogo

        </a>

        <section class="page-title">

            <h2>Detalhes da mídia</h2>

            <p>Informações completas sobre este item.</p>

        </section>

        <!-- Cartão de detalhes -->
        <article class="details-card">

            <div class="details-header">

                <span class="badge badge-<c:out value='${item.tipoMidia}'/>">

                    <c:out value="${item.tipoMidia}"/>

                </span>

                <h2>
                    <c:out value="${item.titulo}"/>
                </h2>

            </div>

            <!-- Informações da mídia -->
            <div class="details-grid">

                <div class="detail-item">

                    <p class="detail-label">ID</p>

                    <p class="detail-value">

                        <c:out value="${item.id}"/>

                    </p>

                </div>

                <div class="detail-item">

                    <p class="detail-label">
                        Autor/Diretor
                    </p>

                    <p class="detail-value">

                        <c:choose>

                            <c:when test="${empty item.autorDiretor}">
                                Não informado
                            </c:when>

                            <c:otherwise>
                                <c:out value="${item.autorDiretor}"/>
                            </c:otherwise>

                        </c:choose>

                    </p>

                </div>

                <div class="detail-item">

                    <p class="detail-label">
                        Ano de lançamento
                    </p>

                    <p class="detail-value">

                        <c:out value="${item.anoLancamento}"
                               default="Não informado"/>

                    </p>

                </div>

                <div class="detail-item">

                    <p class="detail-label">Gênero</p>

                    <p class="detail-value">

                        <c:choose>

                            <c:when test="${empty item.genero}">
                                Não informado
                            </c:when>

                            <c:otherwise>
                                <c:out value="${item.genero}"/>
                            </c:otherwise>

                        </c:choose>

                    </p>

                </div>

            </div>

            <!-- Sinopse -->
            <section class="synopsis">

                <h3>Sinopse</h3>

                <c:choose>

                    <c:when test="${empty item.sinopse}">

                        <p>Nenhuma sinopse informada.</p>

                    </c:when>

                    <c:otherwise>

                        <p><c:out value="${item.sinopse}"/></p>

                    </c:otherwise>

                </c:choose>

            </section>

            <!-- Botões -->
            <div class="form-actions">

                <a class="btn btn-secondary"
                   href="${pageContext.request.contextPath}/midias">

                    Voltar

                </a>

                <a class="btn btn-primary"
                   href="${pageContext.request.contextPath}/midias?acao=editar&amp;id=${item.id}">

                    Editar mídia

                </a>

            </div>

        </article>

    </main>

    <footer class="footer">

        <p>MediaCatalog &bull; Projeto Integrador</p>

    </footer>

</body>

</html>
