package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Centraliza a abertura de conexões com o PostgreSQL.
 */
public class Conexao {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/catalogo_midia";

    private static final String USUARIO = "catalogo_user";

    private static final String SENHA =
            System.getenv("CATALOGO_DB_PASSWORD");

    /**
     * Abre uma conexão usando a senha fornecida pelo ambiente.
     * @return conexão aberta; o chamador deve fechá-la
     * @throws SQLException se o driver ou a conexão falhar
     */
    public static Connection conectar() throws SQLException {

        try {

            Class.forName("org.postgresql.Driver");

        } catch (ClassNotFoundException e) {

            throw new SQLException(
                    "Driver PostgreSQL não encontrado.", e);

        }

        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}