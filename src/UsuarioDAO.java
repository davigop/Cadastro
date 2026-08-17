import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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

    public static boolean emailExiste(String email) {
        String sql = "SELECT * FROM informacoes WHERE email = ?";

        try {
            Connection conexao = Conexao.conectar();

            PreparedStatement ps = conexao.prepareStatement(sql);

            ps.setString(1, email);

            ResultSet resultado = ps.executeQuery();

            if (resultado.next()) {
                return true;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
            return false;
    }

    public static boolean cpfExiste(String cpf) {
        String sql = "SELECT * FROM informacoes WHERE cpf = ?";

        try {
            Connection conexao = Conexao.conectar();

            PreparedStatement ps = conexao.prepareStatement(sql);

            ps.setString(1, cpf);

            ResultSet resultado = ps.executeQuery();

            if (resultado.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Usuario buscarPorEmail(String email){
        String sql = "SELECT * FROM informacoes WHERE email = ?";

        try {

            Connection conexao = Conexao.conectar();

            PreparedStatement ps = conexao.prepareStatement(sql);

            ps.setString(1, email);

            ResultSet resultado = ps.executeQuery();

            if(resultado.next()){
                Usuario usuario = new Usuario();
                usuario.setNome(resultado.getString("nome"));
                usuario.setDataNascimento(resultado.getDate("data_nascimento"));
                usuario.setCpf(resultado.getString("cpf"));
                usuario.setEmail(resultado.getString("email"));
                usuario.setSenha(resultado.getString("senha"));
                usuario.setCep(resultado.getString("cep"));

                return usuario;
            }

        } catch(SQLException e){
            e.printStackTrace();
        }

        return null;
    }

    public boolean alterarSenha(String novaSenha, String email){
        String sql = "UPDATE informacoes SET senha = ? WHERE email = ?";

        try {
            Connection conexao = Conexao.conectar();

            PreparedStatement ps = conexao.prepareStatement(sql);

            ps.setString(1, novaSenha);
            ps.setString(2, email);

            int linhasAlteradas = ps.executeUpdate();

            return linhasAlteradas > 0;

        }catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
