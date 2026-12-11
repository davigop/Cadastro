import javax.swing.undo.UndoableEditSupport;
import java.sql.Date;

void main(){
    Scanner sc = new Scanner(System.in);
    int opcao;
    System.out.println("Sistema iniciado...");
    System.out.println("Selecione uma opção:\n"+
            "1-Cadastro\n"+
            "2-Login\n"+
            "3-Sair");

    Usuario usuario = new Usuario();
    opcao = sc.nextInt();
    sc.nextLine();
    switch (opcao) {
        case 1:
            cadastrarUsuario();
            break;

        case 2:
            login();
            break;

        case 3:
            System.out.println("Programa finalizado!");
            break;
    }
}

public static void cadastrarUsuario(){
    Scanner sc = new Scanner(System.in);
    Usuario usuario = new Usuario();
    //nome
    boolean nomeValido = false;
    while (!nomeValido) {

        System.out.println("Digite seu nome:");
        String nome = sc.nextLine();

        if (Validacao.validarNome(nome)) {

            usuario.setNome(nome);
            nomeValido = true;

        } else {
            System.out.println("Nome inválido. Digite novamente!");
        }
    }

    //dataNascimento;
    boolean dataValida = false;
    while (!dataValida) {
        System.out.println("Digite a data de nascimento (AAAA-MM-DD): ");
        String data = sc.nextLine();

        if (Validacao.validarDataNascimento(data)) {

            usuario.setDataNascimento(Date.valueOf(data));
            dataValida = true;

        } else {
            System.out.println("Data de nascimento inválida! Digite novamente");
        }
    }

    // cpf;
    boolean cpfValido = false;
    while (!cpfValido) {
        System.out.println("Digite seu cpf:");
        String cpf = sc.nextLine();
        if (!Validacao.validarCPF(cpf)) {
            System.out.println("Cpf inválido. Digite novamente");
        } else {
            if (UsuarioDAO.cpfExiste(cpf)) {
                System.out.println("Cpf já cadastrado. Digite novamente");
            } else {
                usuario.setCpf(cpf);
                cpfValido = true;
            }
        }
    }

    // email;
    boolean emailValido = false;
    while (!emailValido) {
        System.out.println("Digite seu E-mail:");
        String email = sc.nextLine();
        if (!Validacao.validarEmail(email)) {
            System.out.println("Email inválido. Digite novamente");
        } else {
            if (UsuarioDAO.emailExiste(email)) {
                System.out.println("Email já cadastrado. Digite novamente");
            } else {
                usuario.setEmail(email);
                emailValido = true;
            }
        }
    }

    // senha;
    boolean senhaValida = false;
    while (!senhaValida) {
        System.out.println("Digite sua senha:");
        System.out.printf(
                "A senha deve conter:%n" +
                        "- Mínimo de 8 caracteres%n" +
                        "- Pelo menos uma letra maiúscula%n" +
                        "- Pelo menos um número%n" +
                        "- Pelo menos um caractere especial%n"
        );
        String senha = sc.nextLine();
        if (Validacao.validarSenha(senha)) {
            usuario.setSenha(senha);
            senhaValida = true;
        } else {
            System.out.println("Senha inválida. Digite novamente");
        }
    }

    // cep;
    boolean cepValido = false;
    while (!cepValido) {
        System.out.println("Digite seu Cep: (xxxxx-xxx)");
        String cep = sc.nextLine();
        if (Validacao.validarCEP(cep)) {
            usuario.setCep(cep);
            cepValido = true;
        } else {
            System.out.println("Cep inválida. Digite novamente");
        }
    }


    UsuarioDAO dao = new UsuarioDAO();
    dao.cadastrar(usuario);
}

public static void login(){
    Scanner sc = new Scanner(System.in);
    UsuarioDAO dao = new UsuarioDAO();
    //pedir email
    System.out.println("Digite seu email");
    String email = sc.nextLine();

    Usuario usuario = dao.buscarPorEmail(email);

    if (usuario == null){
        System.out.println("Email não encontrado");
        return;
    }

    boolean senhaCorreta = false;

    while (!senhaCorreta){
        //pedir senha
        System.out.println("Digite sua senha");
        String senha = sc.nextLine();

        if (usuario.getSenha().equals(senha)){
            senhaCorreta = true;
            System.out.println("Login realizado com sucesso!");
        } else {
            System.out.println("Senha incorreta.");
        }
    }

    menuUsuario(usuario);
}

public static void menuUsuario(Usuario usuario){
    Scanner sc = new Scanner(System.in);

    int opcao;

    System.out.println("======================");
    System.out.println("   ÁREA DO USUÁRIO");
    System.out.println("======================");

    System.out.println("1-Ver meus dados");
    System.out.println("2-Alterar senha");
    System.out.println("3-Sair");

    opcao = sc.nextInt();

    switch (opcao){
        case 1:
            System.out.println("Dados do usuário:");
            System.out.println("Nome: " + usuario.getNome());
            System.out.println("Data de nascimento: " + usuario.getDataNascimento());
            System.out.println("Cpf: " + usuario.getCpf());
            System.out.println("Email: " + usuario.getEmail());
            System.out.println("Cep: " + usuario.getCep());

            menuDados(usuario);
            return;
        case 2:
        alterarSenha(usuario);
        break;
        case 3:
            break;
    }
}

public static void alterarSenha(Usuario usuario) {

    Scanner sc = new Scanner(System.in);
    boolean senhaValida = false;
    boolean senhaAtual = false;

    String novaSenha = "";
    String senhaAntiga;
    //confirmar senha atual para alterar senha
    while(!senhaAtual) {
        System.out.println("Digite sua senha atual.");
        senhaAntiga = sc.nextLine();


        if (senhaAntiga.equals(usuario.getSenha())) {
            System.out.println("Senha correta, troque a senha.");
            senhaAtual = true;

        } else {
            System.out.println("Senha incorreta. Tente novamente");
            senhaAtual = false;
        }
    }

    //digitar nova senha
    while (!senhaValida) {
        System.out.println("Digite sua nova senha: ");
        novaSenha = sc.nextLine();
        
        if (Validacao.validarSenha(novaSenha)) {
            senhaValida = true;
        }else {
            System.out.println("Senha inválida. Tente novamente.");
        }
    }
    //confirmação de nova senha
    String confirmarSenha;
    boolean confirmacaoValida = false;

    while (!confirmacaoValida) {

        System.out.println("Confirme sua nova senha:");
        confirmarSenha = sc.nextLine();

        if (novaSenha.equals(confirmarSenha)) {
            System.out.println("Senha confirmada");
            confirmacaoValida = true;

        } else {

            System.out.println("As senhas não coincidem. Tente novamente.");
        }
    }
    //trocar a senha no banco de dados
    UsuarioDAO dao = new UsuarioDAO();

    if(dao.alterarSenha(novaSenha, usuario.getEmail())){
        usuario.setSenha(novaSenha);
        System.out.println("Senha alterada com sucesso!");
    }else {
        System.out.println("Não foi possível alterar a senha.");
    }
}

public static void menuDados(Usuario usuario){
    Scanner sc = new Scanner(System.in);
    int opcao;
    System.out.println("1-Alterar senha");
    System.out.println("2-finalizar");
    opcao = sc.nextInt();

    switch (opcao){
        case 1:
            alterarSenha(usuario);
            break;

        case 2:
            System.out.println("Programa Finalizado");
            break;
    }

}