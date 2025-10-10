import java.sql.*;

public class Program {
    public static void main(String[] args) {

        String url = "jdbc:mysql://127.0.0.1:3306/ecommerce";
        String senha = "19196523Da@";
        String usuario = "root";

        try {
            Connection conexao = DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conexao bem-sucedida com o MySQL!");

            // Criar um statement e executar o comando
            Statement stmt = conexao.createStatement();
            ResultSet rs = stmt.executeQuery("SHOW TABLES");

            System.out.println("Tabelas disponíveis:");
            while (rs.next()) {
                System.out.println("- " + rs.getString(1));
            }

            rs.close();
            stmt.close();
            conexao.close();
        } catch (SQLException e) {
            System.out.println("Falha ao conectar: " + e.getMessage());
        }
    }
}
