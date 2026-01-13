package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {
    private static Connection conexao = null;
    
    public static Connection getConexao() {
        if (conexao == null) {
            String url = "jdbc:postgresql://localhost:5432/appmusica";
            String username = "postgres";
            String password = "postgres"; 
            
            try {
                Class.forName("org.postgresql.Driver");
                conexao = DriverManager.getConnection(url, username, password);
            } catch (SQLException e) {
                e.printStackTrace();
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        return conexao;
    }
}