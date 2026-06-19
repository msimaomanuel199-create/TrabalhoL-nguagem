package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexao {

    private static final String URL      =
            "jdbc:mysql://localhost:3306/clinica_angola?useSSL" +
                    "=false&serverTimezone=Africa/Luanda&allowPublicKeyRetrieval=true";
    private static final String USUARIO  = "root";
    private static final String SENHA    = ""; // Altera para a tua senha do MySQL

    // Construtor privado — ninguém instancia esta classe directamente
    private Conexao() {}

    /**
     * Devolve uma nova conexão com o banco de dados.
     * Cada DAO abre e fecha a sua própria conexão (try-with-resources).
     */
    public static Connection getConexao() throws SQLException {
        try {
            // Garante que o driver MySQL é carregado
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL não encontrado. Verifica o pom.xml.", e);
        }
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    /**
     * Testa se a conexão está activa. Útil para diagnósticos.
     */
    public static boolean testarConexao() {
        try (Connection con = getConexao()) {
            return con != null && !con.isClosed();
        } catch (SQLException e) {
            System.err.println("ERRO de conexão: " + e.getMessage());
            return false;
        }
    }
}
