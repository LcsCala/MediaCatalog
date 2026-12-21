
package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.ItemMidia;
import service.ItemMidiaService;

/**
 * Controller responsável pelas requisições
 * relacionadas ao catálogo de mídias.
 */
@WebServlet("/midias")
public class MidiaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ItemMidiaService service =
            new ItemMidiaService();

    // Processar requisições GET
    /**
     * Encaminha consultas e abertura de formulários.
     * @param request requisição HTTP
     * @param response resposta HTTP
     * @throws ServletException se o processamento falhar
     * @throws IOException se ocorrer falha de entrada ou saída
     */
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao");

        try {

            if ("novo".equals(acao)) {

                abrirCadastro(request, response);

            } else if ("detalhes".equals(acao)) {

                visualizarDetalhes(request, response);

            } else if ("editar".equals(acao)) {

                abrirEdicao(request, response);

            } else {

                listarMidias(request, response);
            }

        } catch (IllegalArgumentException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage());

        } catch (SQLException e) {

            throw new ServletException(
                    "Erro ao consultar mídias.", e);
        }
    }

    // Processar requisições POST
    /**
     * Processa operações de cadastro, edição e exclusão.
     * @param request requisição HTTP
     * @param response resposta HTTP
     * @throws ServletException se o processamento falhar
     * @throws IOException se ocorrer falha de entrada ou saída
     */
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String acao = request.getParameter("acao");

        try {

            if ("excluir".equals(acao)) {

                excluirMidia(request, response);

            } else if ("editar".equals(acao)) {

                salvarMidia(request, response, true);

            } else if (acao == null
                    || "cadastrar".equals(acao)) {

                salvarMidia(request, response, false);

            } else {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Ação inválida.");
            }

        } catch (IllegalArgumentException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage());

        } catch (SQLException e) {

            throw new ServletException(
                    "Erro ao modificar mídia.", e);
        }
    }

    // Abrir formulário de cadastro
    private void abrirCadastro(HttpServletRequest request,
                               HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/cadastrar.jsp")
               .forward(request, response);
    }

    // Listar ou pesquisar mídias
    private void listarMidias(HttpServletRequest request,
                              HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        String busca = request.getParameter("busca");

        List<ItemMidia> itens = service.pesquisar(busca);

        request.setAttribute("busca", busca);
        request.setAttribute("itens", itens);

        request.getRequestDispatcher(
                "/WEB-INF/views/listar.jsp")
               .forward(request, response);
    }

    // Visualizar detalhes de uma mídia
    private void visualizarDetalhes(HttpServletRequest request,
                                    HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        ItemMidia item = carregarMidia(request, response);

        if (item == null) {

            return;
        }

        request.setAttribute("item", item);

        request.getRequestDispatcher(
                "/WEB-INF/views/detalhes.jsp")
               .forward(request, response);
    }

    // Abrir formulário de edição
    private void abrirEdicao(HttpServletRequest request,
                             HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        ItemMidia item = carregarMidia(request, response);

        if (item == null) {

            return;
        }

        request.setAttribute("item", item);

        request.getRequestDispatcher(
                "/WEB-INF/views/editar.jsp")
               .forward(request, response);
    }

    // Buscar uma mídia e verificar se ela existe
    private ItemMidia carregarMidia(HttpServletRequest request,
                                    HttpServletResponse response)
            throws SQLException, IOException {

        int id = obterId(request);

        ItemMidia item = service.buscarPorId(id);

        if (item == null) {

            response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Mídia não encontrada.");
        }

        return item;
    }

    // Cadastrar ou atualizar uma mídia
    private void salvarMidia(HttpServletRequest request,
                             HttpServletResponse response,
                             boolean edicao)
            throws SQLException, IOException {

        ItemMidia item = criarItem(request);

        if (edicao) {

            item.setId(obterId(request));

            boolean atualizado = service.atualizar(item);

            if (!atualizado) {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Mídia não encontrada.");

                return;
            }

        } else {

            service.cadastrar(item);
        }

        redirecionarListagem(request, response);
    }

    // Excluir uma mídia
    private void excluirMidia(HttpServletRequest request,
                              HttpServletResponse response)
            throws SQLException, IOException {

        int id = obterId(request);

        boolean excluido = service.excluir(id);

        if (!excluido) {

            response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Mídia não encontrada.");

            return;
        }

        redirecionarListagem(request, response);
    }

    // Criar um objeto a partir dos dados do formulário
    private ItemMidia criarItem(HttpServletRequest request) {

        ItemMidia item = new ItemMidia();

        item.setTitulo(request.getParameter("titulo"));

        item.setAutorDiretor(
                request.getParameter("autorDiretor"));

        item.setGenero(request.getParameter("genero"));

        item.setSinopse(request.getParameter("sinopse"));

        item.setTipoMidia(request.getParameter("tipoMidia"));

        String anoTexto = request.getParameter("anoLancamento");

        Integer anoLancamento = null;

        try {

            if (anoTexto != null && !anoTexto.isBlank()) {

                anoLancamento = Integer.valueOf(anoTexto);
            }

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "Ano de lançamento inválido.");
        }

        item.setAnoLancamento(anoLancamento);

        return item;
    }

    // Obter e converter o ID da requisição
    private int obterId(HttpServletRequest request) {

        try {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            if (id <= 0) {

                throw new IllegalArgumentException(
                        "ID inválido.");
            }

            return id;

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "ID inválido.");
        }
    }

    // Redirecionar para a página de listagem
    private void redirecionarListagem(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        response.sendRedirect(
                request.getContextPath() + "/midias");
    }
}
