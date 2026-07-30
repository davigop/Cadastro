import java.sql.Date;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.Period;
import java.lang.String;

public class Validacao {
    public static boolean validarNome(String nome){
        //primeira regra
        if (nome.isBlank()){
            return false;
        }
        //segunda regra
        if (nome.length() < 3){
            return false;
        }
        //terceira regra
        if (nome.length() > 100){
            return false;
        }
        //quarta regra
        if (!nome.matches("[A-Za-zÀ-ÿ ]+")) {
            return false;
        }

        return true;
    }

    public static boolean validarDataNascimento(String data){
        //primeira regra: data de nascimento não pode estar em branco
        if (data.isBlank()){
            return false;
        }
        //segunda regra: data de nascimento deve ser informada corretamente
        try{
            Date.valueOf(data);
        } catch (Exception e) {
            return false;
        }
        //terceira regra: data de nascimento não pode ser futura
        LocalDate hoje = LocalDate.now();

        LocalDate nascimento = LocalDate.parse(data);

        if (nascimento.isAfter(hoje)){
            return false;
        }
        //quarta regra: deve ser maior que 18 anos
        Period idade = Period.between(nascimento,hoje);
        if (idade.getYears() < 18){
            return false;
        }

        return true;
    }

    public static boolean validarCPF(String cpf){
        System.out.println("Recebi: " + cpf);
        //primeira regra
        if (cpf.isBlank()){
            System.out.println("ERRO: VAZIO");
            return false;
        }
        //segunda regra
        if (cpf.length() != 11){
            System.out.println("ERRO: GRANDE DEMAIS");
            return false;
        }
        //terceira regra
        if (!cpf.matches("\\d+")){
            System.out.println("ERRO: POSSUI LETRAS ");
            return false;
        }
        //quarta regra

        boolean todosIguais = true;

        for (int i = 1; i < cpf.length(); i++) {
            if (cpf.charAt(i) != cpf.charAt(0)){
                todosIguais = false;
                break;
            }
        }

        if (todosIguais){
            System.out.println("ERRO: TODOS IGUAIS");
            return false;
        }
        //quinta regra
        int soma = 0;
        for (int i = 0; i < 9; i++) {
            int numero =  cpf.charAt(i) - '0';
            int peso = 10 - i;
            soma += numero * peso;
        }

        int resto = soma % 11;
        int resultadoUm = 11 - (resto);

        if (resultadoUm >= 10){
            resultadoUm = 0;
        }
        if (resultadoUm != cpf.charAt(9) - '0'){
            System.out.println("ERRO: PRIMEIRO DIGITO");
            return false;
        }

        int somaDois = 0;
        for (int i = 0; i < 10; i++) {
            int numero;
            if ( i == 9){
                numero = resultadoUm;
            }else {
                numero = cpf.charAt(i) - '0';
            }

            int peso = 11 - i;
            somaDois += numero * peso;
        }

        int restoDois = somaDois % 11;
        int resultadoDois = 11 - (restoDois);

        if (resultadoDois >= 10){
            resultadoDois = 0;
        }
        if (resultadoDois != cpf.charAt(10) - '0'){
            System.out.println("ERRO: SEGUNDO DIGITO");
            return false;
        }

        return true;
    }

    public static boolean validarEmail(String email){
        //primeira regra
        if (email.isBlank()){
            return false;
        }
        //segunda regra
        if (!email.contains("@")){
            return false;
        }
        //terceira regra
        if (!email.contains(".")){
            return false;
        }
        //quarta regra
        if (email.indexOf("@") <= 0){
            return false;
        }
        //quinta regra
        int posicaoArroba = email.indexOf("@");
        int posicaoPonto = email.lastIndexOf(".");
        if (posicaoPonto < posicaoArroba){
            return false;
        }
        //sexta regra
        if (email.endsWith(".")){
            return false;
        }
        //sétima regra
        if (email.indexOf("@") != email.lastIndexOf("@")){
            return false;
        }

        return true;
    }

    public static boolean validarSenha(String senha){
        //primeira regra
        if (senha.isBlank()){
            return false;
        }
        //segunda regra
        if (senha.length() < 8){
            return false;
        }
        //terceira regra
        boolean temMaiuscula = false;
        for (int i = 0; i < senha.length(); i++) {
            if (Character.isUpperCase(senha.charAt(i))){
                temMaiuscula = true;
                break;
            }
        }

        if(!temMaiuscula){
            return false;
        }
        //quarta regra
        boolean temNumero = false;
        for (int i = 0; i < senha.length(); i++) {
            if (Character.isDigit(senha.charAt(i))){
                temNumero = true;
                break;
            }
        }
        if (!temNumero){
            return false;
        }
        //quinta regra
        boolean temEspecial = false;

        for (int i = 0; i < senha.length(); i++) {
            if (!Character.isLetterOrDigit(senha.charAt(i))){
                temEspecial = true;
                break;
            }
        }

        if (!temEspecial){
            return false;
        }
        return true;
    }

    public static boolean validarCEP(String cep){
        //primeira regra
        if (cep.isBlank()){
            return false;
        }
        //segunda regra
        if (cep.length() != 9){
            return false;
        }
        //terceira regra
        if (cep.charAt(5) != '-'){
            return false;
        }
        //quarta regra
        for (int i = 0; i < cep.length(); i++) {

            if (i == 5){
                continue;
            }
            //verificar se cep.charAt(i) é um número
            if (!Character.isDigit(cep.charAt(i))){
                return false;
            }

        }
        //quinta regra


        return true;
    }
}
