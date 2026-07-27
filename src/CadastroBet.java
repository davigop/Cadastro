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
    System.out.println("Digite seu E-mail:");
    String email = sc.nextLine();
    usuario.setEmail(email);
    // senha;
    System.out.println("Digite sua senha:");
    String senha = sc.nextLine();
    usuario.setSenha(senha);
    // cep;
    System.out.println("Digite seu Cep:");
    String cep = sc.nextLine();
    usuario.setCep(cep);


    UsuarioDAO dao = new UsuarioDAO();
    dao.cadastrar(usuario);

}