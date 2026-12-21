
<%@ page contentType="text/html;charset=UTF-8"
         pageEncoding="UTF-8"
         isErrorPage="true" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!-- Recuperar o código HTTP do erro -->
<c:set var="codigo"
       value="${requestScope['javax.servlet.error.status_code']}"/>

<!-- Definir as mensagens de acordo com o erro -->
<c:choose>

    <c:when test="${codigo eq 400}">

        <c:set var="titulo"
               value="Requisição inválida"/>

        <c:set var="descricao"
               value="Os dados enviados são inválidos. Verifique as informações e tente novamente."/>

    </c:when>

    <c:when test="${codigo eq 403}">

        <c:set var="titulo"
               value="Acesso não permitido"/>

        <c:set var="descricao"
               value="Não foi possível validar a segurança da sua requisição. Retorne ao catálogo e tente novamente."/>

    </c:when>

    <c:when test="${codigo eq 404}">

        <c:set var="titulo"
               value="Página não encontrada"/>

        <c:set var="descricao"
               value="A página ou mídia que você está procurando não existe ou foi removida."/>

    </c:when>

    <c:when test="${codigo eq 405}">

        <c:set var="titulo"
               value="Método não permitido"/>

        <c:set var="descricao"
               value="A operação solicitada não é permitida nesta página."/>

    </c:when>

    <c:otherwise>

        <c:set var="titulo"
               value="Erro interno do servidor"/>

        <c:set var="descricao"
               value="Ocorreu um problema inesperado. Tente novamente mais tarde."/>

    </c:otherwise>

</c:choose>

<!DOCTYPE html>
<html lang="pt-BR">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>
        MediaCatalog | <c:out value="${titulo}"/>
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/erro.css">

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

    <!-- Conteúdo principal -->
    <main class="container error-container">

        <section class="error-card">

            <div class="error-icon"
                 aria-hidden="true">

                &#9888;

            </div>

            <p class="error-code">

                <c:out value="${codigo}"
                       default="500"/>

            </p>

            <h2 class="error-title">

                <c:out value="${titulo}"/>

            </h2>

            <p class="error-description">

                <c:out value="${descricao}"/>

            </p>

            <div class="error-actions">

                <a class="btn btn-primary"
                   href="${pageContext.request.contextPath}/midias">

                    &larr; Voltar para o catálogo

                </a>

            </div>

        </section>

    </main>

    <!-- Rodapé -->
    <footer class="footer">

        <p>MediaCatalog &bull; Projeto Integrador</p>

    </footer>

</body>

</html>
