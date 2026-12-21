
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

    <title>MediaCatalog | Cadastrar mídia</title>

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

            <h2>Cadastrar mídia</h2>

            <p>Adicione um novo item à sua coleção.</p>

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
                   value="cadastrar">

            <!-- Título -->
            <div class="form-group">

                <label for="titulo">
                    Título <span class="required">*</span>
                </label>

                <input type="text"
                       class="form-control"
                       id="titulo"
                       name="titulo"
                       placeholder="Digite o título da mídia"
                       maxlength="200"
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
                       placeholder="Digite o nome do autor ou diretor"
                       maxlength="150">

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
                           placeholder="Ex.: 2014">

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
                           placeholder="Ex.: Ficção científica"
                           maxlength="100">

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

                    <option value="">
                        Selecione o tipo
                    </option>

                    <option value="LIVRO">Livro</option>

                    <option value="FILME">Filme</option>

                    <option value="SERIE">Série</option>

                </select>

            </div>

            <!-- Sinopse -->
            <div class="form-group">

                <label for="sinopse">Sinopse</label>

                <textarea class="form-control"
                          id="sinopse"
                          name="sinopse"
                          rows="5"
                          maxlength="5000"
                          placeholder="Escreva uma breve descrição..."></textarea>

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

                    Cadastrar mídia

                </button>

            </div>

        </form>

    </main>

    <footer class="footer">

        <p>MediaCatalog &bull; Projeto Integrador</p>

    </footer>

</body>

</html>
