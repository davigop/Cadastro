import java.sql.Connection;
import java.sql.PreparedStatement;

public class UsuarioDAO {
    public void cadastrar(Usuario usuario) {
        Connection conexao = Conexao.conectar();

        String sql = "INSERT INTO informacoes(nome,data_nascimento,cpf,email,senha,cep) VALUES (?,?,?,?,?,?)";

        try {
            PreparedStatement ps = conexao.prepareStatement(sql);

            ps.setString(1, usuario.getNome());
            ps.setDate(2, usuario.getDataNascimento());
            ps.setString(3, usuario.getCpf());
            ps.setString(4, usuario.getEmail());
            ps.setString(5, usuario.getSenha());
            ps.setString(6, usuario.getCep());

            ps.executeUpdate();

            System.out.println("Usuário cadastrado!");

            conexao.close();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
