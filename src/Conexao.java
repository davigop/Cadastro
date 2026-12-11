
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class Conexao {

    public static Connection conectar() {

        Properties propriedades = new Properties();

        try (FileInputStream arquivo = new FileInputStream(".env")) {
            propriedades.load(arquivo);
        } catch (IOException e) {
            System.out.println("Erro ao carregar configurações: " + e.getMessage());
            return null;
        }

        String url = propriedades.getProperty("DB_URL");
        String usuario = propriedades.getProperty("DB_USER");
        String senha = propriedades.getProperty("DB_PASSWORD");

        try {
            Connection conexao = DriverManager.getConnection(url, usuario, senha);
            return conexao;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
