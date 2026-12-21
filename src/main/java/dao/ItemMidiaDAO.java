package dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.ItemMidia;
import util.Conexao;

/**
 * Realiza a persistência das mídias via JDBC com consultas parametrizadas.
 */
public class ItemMidiaDAO {

    /**
     * Insere uma mídia.
     * @param item mídia a cadastrar
     * @throws SQLException se ocorrer falha no banco de dados
     */
    public void cadastrar(ItemMidia item) throws SQLException {


        String sql = """
                INSERT INTO item_midia
                (titulo, autor_diretor, ano_lancamento,
                 genero, sinopse, tipo_midia)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, item.getTitulo());
            stmt.setString(2, item.getAutorDiretor());
            stmt.setObject(3, item.getAnoLancamento());
            stmt.setString(4, item.getGenero());
            stmt.setString(5, item.getSinopse());
            stmt.setString(6, item.getTipoMidia());

            stmt.executeUpdate();
        }
    }
    
    /**
     * Lista todas as mídias.
     * @return lista de mídias
     * @throws SQLException se ocorrer falha no banco de dados
     */
    public List<ItemMidia> listar() throws SQLException {

        List<ItemMidia> itens = new ArrayList<>();

        String sql = "SELECT * FROM item_midia ORDER BY id";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                itens.add(mapearItem(rs));

            }
        }

        return itens;
    }
    
    //
    /**
     * Busca uma mídia pelo identificador.
     * @param id identificador da mídia
     * @return mídia encontrada ou null
     * @throws SQLException se ocorrer falha no banco de dados
     */
    public ItemMidia buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM item_midia WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    return mapearItem(rs);

                }
            }
        }

        return null;
    }
    
    //
    /**
     * Atualiza uma mídia existente.
     * @param item mídia com identificador e dados atualizados
     * @return true se um registro foi atualizado
     * @throws SQLException se ocorrer falha no banco de dados
     */
    public boolean atualizar(ItemMidia item) throws SQLException {

        String sql = """
                UPDATE item_midia
                SET titulo = ?,
                    autor_diretor = ?,
                    ano_lancamento = ?,
                    genero = ?,
                    sinopse = ?,
                    tipo_midia = ?
                WHERE id = ?
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, item.getTitulo());
            stmt.setString(2, item.getAutorDiretor());
            stmt.setObject(3, item.getAnoLancamento());
            stmt.setString(4, item.getGenero());
            stmt.setString(5, item.getSinopse());
            stmt.setString(6, item.getTipoMidia());
            stmt.setInt(7, item.getId());

            return stmt.executeUpdate() > 0;
        }
    }
    
    /**
     * Remove uma mídia pelo identificador.
     * @param id identificador da mídia
     * @return true se um registro foi removido
     * @throws SQLException se ocorrer falha no banco de dados
     */
    public boolean excluir(int id) throws SQLException {

        String sql = "DELETE FROM item_midia WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            return stmt.executeUpdate() > 0;
        }
    }
    
    //
    /**
     * Pesquisa títulos parcialmente, sem distinguir maiúsculas.
     * @param titulo texto da pesquisa
     * @return lista de resultados
     * @throws SQLException se ocorrer falha no banco de dados
     */
    public List<ItemMidia> buscarPorTitulo(String titulo) throws SQLException {

        List<ItemMidia> itens = new ArrayList<>();

        String sql = """
                SELECT * FROM item_midia
                WHERE titulo ILIKE ?
                ORDER BY titulo
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + titulo + "%");

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    itens.add(mapearItem(rs));

                }
            }
        }

        return itens;
    }
    
    private ItemMidia mapearItem(ResultSet rs) throws SQLException {

        ItemMidia item = new ItemMidia();

        item.setId(rs.getInt("id"));
        item.setTitulo(rs.getString("titulo"));
        item.setAutorDiretor(rs.getString("autor_diretor"));
        item.setAnoLancamento(
                rs.getObject("ano_lancamento", Integer.class));
        item.setGenero(rs.getString("genero"));
        item.setSinopse(rs.getString("sinopse"));
        item.setTipoMidia(rs.getString("tipo_midia"));

        return item;
    }
}