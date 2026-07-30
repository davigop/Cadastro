import java.sql.Date;

void main(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Sistema de cadastro iniciado...");
    Usuario usuario = new Usuario();

    //nome
    boolean nomeValido = false;
    while (!nomeValido) {

        System.out.println("Digite seu nome:");
        String nome = sc.nextLine();

        if (Validacao.validarNome(nome)){

            usuario.setNome(nome);
            nomeValido = true;

        }else {
            System.out.println("Nome inválido. Digite novamente!");
        }
    }

    // dataNascimento;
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
        System.out.println("Cpf digitado: " + cpf);
        if (Validacao.validarCPF(cpf)){
            usuario.setCpf(cpf);
            cpfValido = true;
        }else {
            System.out.println("Cpf inválido, Digite novamente");
        }
    }

    // email;
    boolean emailValido = false;
    while (!emailValido) {
        System.out.println("Digite seu E-mail:");
        String email = sc.nextLine();
        if (Validacao.validarEmail(email)){
            usuario.setEmail(email);
            emailValido = true;
        } else {
            System.out.println("Email inválido. Digite novamente");
        }
    }

    // senha;
    boolean senhaValida = false;
    while (!senhaValida) {
        System.out.println("Digite sua senha:");
        String senha = sc.nextLine();
        if (    Validacao.validarSenha(senha)){
            usuario.setSenha(senha);
            senhaValida = true;
        }else {
            System.out.println("Senha inválida. Digite novamente");
        }
    }
    // cep;
    boolean cepValido = false;
    while (!senhaValida) {
        System.out.println("Digite seu Cep:");
        String cep = sc.nextLine();
        if (Validacao.validarCEP(cep)){
            usuario.setCep(cep);
            cepValido = true;
        }else {
            System.out.println("Senha inválida. Digite novamente");
        }
    }



    UsuarioDAO dao = new UsuarioDAO();
    dao.cadastrar(usuario);

}