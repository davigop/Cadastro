import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    public static Connection conectar() {
        //abre conexão
        String url = "jdbc:mysql://localhost:3306/cadastro";
        String usuario = "root";
        String senha = "Davilindo8$$";
        //devolve conexão
        try {

            Connection conexao = DriverManager.getConnection(url, usuario, senha);

            return conexao;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}