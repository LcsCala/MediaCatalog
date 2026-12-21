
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

    <title>MediaCatalog | Editar mídia</title>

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

    <main class="container container-small">

        <a class="back-link"
           href="${pageContext.request.contextPath}/midias">

            &larr; Voltar para o catálogo

        </a>

        <section class="page-title">

            <h2>Editar mídia</h2>

            <p>
                Atualize as informações de
                <c:out value="${item.titulo}"/>.
            </p>

        </section>

        <form class="form-card"
              action="${pageContext.request.contextPath}/midias"
              method="post">

            <!-- Token de segurança -->
            <input type="hidden"
                   name="csrfToken"
                   value="<c:out value='${sessionScope.csrfToken}'/>">

            <input type="hidden"
                   name="acao"
                   value="editar">

            <input type="hidden"
                   name="id"
                   value="${item.id}">

            <!-- Título -->
            <div class="form-group">

                <label for="titulo">
                    Título <span class="required">*</span>
                </label>

                <input type="text"
                       class="form-control"
                       id="titulo"
                       name="titulo"
                       maxlength="200"
                       value="<c:out value='${item.titulo}'/>"
                       required>

            </div>

            <!-- Autor/Diretor -->
            <div class="form-group">

                <label for="autorDiretor">
                    Autor/Diretor
                </label>

                <input type="text"
                       class="form-control"
                       id="autorDiretor"
                       name="autorDiretor"
                       maxlength="150"
                       value="<c:out value='${item.autorDiretor}'/>">

            </div>

            <div class="form-row">

                <!-- Ano -->
                <div class="form-group">

                    <label for="anoLancamento">
                        Ano de lançamento
                    </label>

                    <input type="number"
                           class="form-control"
                           id="anoLancamento"
                           name="anoLancamento"
                           min="1"
                           max="9999"
                           step="1"
                           value="${item.anoLancamento}">

                </div>

                <!-- Gênero -->
                <div class="form-group">

                    <label for="genero">
                        Gênero
                    </label>

                    <input type="text"
                           class="form-control"
                           id="genero"
                           name="genero"
                           maxlength="100"
                           value="<c:out value='${item.genero}'/>">

                </div>

            </div>

            <!-- Tipo de mídia -->
            <div class="form-group">

                <label for="tipoMidia">
                    Tipo de mídia
                    <span class="required">*</span>
                </label>

                <select class="form-control"
                        id="tipoMidia"
                        name="tipoMidia"
                        required>

                    <option value="LIVRO"
                        ${item.tipoMidia eq 'LIVRO' ? 'selected' : ''}>

                        Livro

                    </option>

                    <option value="FILME"
                        ${item.tipoMidia eq 'FILME' ? 'selected' : ''}>

                        Filme

                    </option>

                    <option value="SERIE"
                        ${item.tipoMidia eq 'SERIE' ? 'selected' : ''}>

                        Série

                    </option>

                </select>

            </div>

            <!-- Sinopse -->
            <div class="form-group">

                <label for="sinopse">Sinopse</label>

                <textarea class="form-control"
                          id="sinopse"
                          name="sinopse"
                          rows="5"
                          maxlength="5000"><c:out value="${item.sinopse}"/></textarea>

            </div>

            <p class="form-hint">
                * Campos obrigatórios
            </p>

            <div class="form-actions">

                <a class="btn btn-secondary"
                   href="${pageContext.request.contextPath}/midias">

                    Cancelar

                </a>

                <button class="btn btn-primary"
                        type="submit">

                    Salvar alterações

                </button>

            </div>

        </form>

    </main>

    <footer class="footer">

        <p>MediaCatalog &bull; Projeto Integrador</p>

    </footer>

</body>

</html>
