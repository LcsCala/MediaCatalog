
package service;

import java.sql.SQLException;
import java.util.List;

import dao.ItemMidiaDAO;
import model.ItemMidia;

/**
 * Responsável pelas regras de negócio
 * e validações do catálogo de mídias.
 */
public class ItemMidiaService {

    private final ItemMidiaDAO dao = new ItemMidiaDAO();

    // Constantes de validação
    private static final int LIMITE_TITULO = 200;
    private static final int LIMITE_AUTOR = 150;
    private static final int LIMITE_GENERO = 100;
    private static final int LIMITE_SINOPSE = 5000;

    private static final int ANO_MINIMO = 1;
    private static final int ANO_MAXIMO = 9999;

    // Cadastrar uma mídia
    /**
     * Insere uma mídia.
     * @param item mídia a cadastrar
     * @throws SQLException se ocorrer falha no banco de dados
     * @throws IllegalArgumentException se os dados forem inválidos
     */
    public void cadastrar(ItemMidia item)
            throws SQLException {

        validar(item);

        dao.cadastrar(item);
    }

    // Listar todas as mídias
    /**
     * Lista todas as mídias.
     * @return lista de mídias
     * @throws SQLException se ocorrer falha no banco de dados
     */
    public List<ItemMidia> listar()
            throws SQLException {

        return dao.listar();
    }

    // Pesquisar mídias pelo título
    /**
     * Pesquisa títulos parcialmente, sem distinguir maiúsculas.
     * @param busca texto da pesquisa; vazio lista todas as mídias
     * @return lista de resultados
     * @throws SQLException se ocorrer falha no banco de dados
     * @throws IllegalArgumentException se os dados forem inválidos
     */
    public List<ItemMidia> pesquisar(String busca)
            throws SQLException {

        if (busca == null || busca.isBlank()) {

            return dao.listar();
        }

        busca = busca.trim();

        validarTamanho(
                busca,
                LIMITE_TITULO,
                "Pesquisa");

        return dao.buscarPorTitulo(busca);
    }

    // Buscar uma mídia pelo ID
    /**
     * Busca uma mídia pelo identificador.
     * @param id identificador da mídia
     * @return mídia encontrada ou null
     * @throws SQLException se ocorrer falha no banco de dados
     * @throws IllegalArgumentException se os dados forem inválidos
     */
    public ItemMidia buscarPorId(int id)
            throws SQLException {

        validarId(id);

        return dao.buscarPorId(id);
    }

    // Atualizar uma mídia existente
    /**
     * Atualiza uma mídia existente.
     * @param item mídia com identificador e dados atualizados
     * @return true se um registro foi atualizado
     * @throws SQLException se ocorrer falha no banco de dados
     * @throws IllegalArgumentException se os dados forem inválidos
     */
    public boolean atualizar(ItemMidia item)
            throws SQLException {

        validar(item);

        validarId(item.getId());

        return dao.atualizar(item);
    }

    // Excluir uma mídia
    /**
     * Remove uma mídia pelo identificador.
     * @param id identificador da mídia
     * @return true se um registro foi removido
     * @throws SQLException se ocorrer falha no banco de dados
     * @throws IllegalArgumentException se os dados forem inválidos
     */
    public boolean excluir(int id)
            throws SQLException {

        validarId(id);

        return dao.excluir(id);
    }

    // Validar o identificador
    private void validarId(int id) {

        if (id <= 0) {

            throw new IllegalArgumentException(
                    "ID inválido.");
        }
    }

    // Validar os dados de uma mídia
    private void validar(ItemMidia item) {

        if (item == null) {

            throw new IllegalArgumentException(
                    "Mídia inválida.");
        }

        // Normalizar os campos de texto
        item.setTitulo(normalizar(item.getTitulo()));

        item.setAutorDiretor(
                normalizar(item.getAutorDiretor()));

        item.setGenero(normalizar(item.getGenero()));

        item.setSinopse(normalizar(item.getSinopse()));

        // Validar campos obrigatórios
        validarObrigatorio(
                item.getTitulo(),
                "Título");

        validarObrigatorio(
                item.getTipoMidia(),
                "Tipo de mídia");

        // Validar tamanho dos campos
        validarTamanho(
                item.getTitulo(),
                LIMITE_TITULO,
                "Título");

        validarTamanho(
                item.getAutorDiretor(),
                LIMITE_AUTOR,
                "Autor/Diretor");

        validarTamanho(
                item.getGenero(),
                LIMITE_GENERO,
                "Gênero");

        validarTamanho(
                item.getSinopse(),
                LIMITE_SINOPSE,
                "Sinopse");

        // Validar ano e tipo de mídia
        validarAno(item.getAnoLancamento());

        validarTipo(item.getTipoMidia());
    }

    // Validar um campo obrigatório
    private void validarObrigatorio(
            String valor,
            String campo) {

        if (valor == null || valor.isBlank()) {

            throw new IllegalArgumentException(
                    campo + " é obrigatório.");
        }
    }

    // Validar o tamanho de um campo
    private void validarTamanho(
            String valor,
            int limite,
            String campo) {

        if (valor != null && valor.length() > limite) {

            throw new IllegalArgumentException(
                    campo + " deve possuir no máximo "
                    + limite + " caracteres.");
        }
    }

    // Validar o ano de lançamento
    private void validarAno(Integer ano) {

        if (ano != null
                && (ano < ANO_MINIMO
                || ano > ANO_MAXIMO)) {

            throw new IllegalArgumentException(
                    "Ano de lançamento deve estar entre "
                    + ANO_MINIMO + " e " + ANO_MAXIMO + ".");
        }
    }

    // Validar o tipo de mídia
    private void validarTipo(String tipo) {

        if (!"LIVRO".equals(tipo)
                && !"FILME".equals(tipo)
                && !"SERIE".equals(tipo)) {

            throw new IllegalArgumentException(
                    "Tipo de mídia inválido.");
        }
    }

    // Remover espaços desnecessários
    // e converter textos vazios em null
    private String normalizar(String valor) {

        if (valor == null || valor.isBlank()) {

            return null;
        }

        return valor.trim();
    }
}
