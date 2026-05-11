package programacaoaps;

import java.util.Scanner;

public class senhaforte {
    public static void main(String[] args) {

        System.out.println("Esse programa ira testar a criacão de senhas");

        Scanner usuario = new Scanner(System.in);
        String senhaPrincipal = "";
        int menu = 0;

        while (menu != 4) {

            System.out.println("MENU");
            System.out.println("1 - Definir senha");
            System.out.println("2 - Ver senha cadastrada");
            System.out.println("3 - Testar senha");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            menu = usuario.nextInt();
            usuario.nextLine(); // bug java limpar scanner

            switch (menu) {

                case 1:
                    System.out.println("\n--- Definicao de senha ---");
                    System.out.println("Digite sua senha ( no minimo 12 digitos, 1 letra maiuscula e 1 caractere especial):");
                    String tentativa = usuario.nextLine();

                    //validação senha
                    boolean senhaTamanho = tentativa.length() >= 12;
                    boolean senhaMaiuscula = false;
                    boolean senhaCaractere = false;

                    int i = 0;
                    while (i < tentativa.length()) {
                        char c = tentativa.charAt(i);

                        if (Character.isUpperCase(c)) {
                            senhaMaiuscula = true;
                        }

                        if (c == '!' || c == '@' || c == '#' || c == '$' || c == '%' || c == '&' || c == '*') {
                            senhaCaractere = true;
                        }

                        i++;
                    }

                    if (senhaTamanho && senhaMaiuscula && senhaCaractere) {
                        senhaPrincipal = tentativa;
                        System.out.println("Senha cadastrada com sucesso!");
                    } else {
                        // mostra exatamente o que está faltando
                        if (senhaTamanho == false) {
                            System.out.println("Erro: a senha deve ter no minimo 12 digitos");
                        }
                        if (senhaMaiuscula == false) {
                            System.out.println("Erro: a senha deve ter pelo menos 1 letra maiuscula!");
                        }
                        if (senhaCaractere == false) {
                            System.out.println("Erro: a senha deve ter pelo menos 1 caractere especial (! @ # $ % & *)");
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n Verificação de senha ");
                    if (senhaPrincipal.length() == 0) {
                        System.out.println("A senha ainda não foi cadastrada");
                    } else {
                        System.out.println("Sua senha cadastrada é: " + senhaPrincipal);
                    }
                    break;

                case 3:
                    System.out.println("\n Teste de senha ");
                    if (senhaPrincipal.length() == 0){
                        System.out.println("Cadastre uma senha primeiro (opção 1)!");
                    } else {
                        System.out.print("Digite sua senha para testar: ");
                        String senhaDigitada = usuario.nextLine();

                        if (senhaDigitada.equals(senhaPrincipal)) {
                            System.out.println("Senha correta! Acesso permitido.");
                        } else {
                            System.out.println("Senha errada! Tente novamente.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saindo");
                    break;

                default:
                    System.out.println("Escolha entre 1 e 4.");
            }
        }

        usuario.close();
    }
}