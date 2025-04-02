package br.com.loja;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int option = 0;

        do {
            // Exibe o menu
            exibirMenu();
            option = sc.nextInt();
            sc.nextLine();

            switch(option) {
                case 1:
                    cadastrarUsuario(sc);
                    break;
                case 2:
                    opcao2(sc);
                    break;
                case 3:
                    opcao3(sc);
                    break;
                case 0:
                    System.out.println("Saindo");
                    break;
                default:
                    System.out.println("Opcao invalida");
            }
        } while(option != 0);

        sc.close();
    }

    private static void exibirMenu() {
        System.out.println("\n1- Cadastro de Usuário");
        System.out.println("Opcao 2");
        System.out.println("Opcao 3");
        System.out.println("Sair 0");
    }

    private static void cadastrarUsuario(Scanner sc) {
        System.out.println("\n--- Cadastro de Usuario ---");
        System.out.print("Digite o nome: ");
        String nome = sc.nextLine();
        System.out.print("Digite o email: ");
        String email = sc.nextLine();
        System.out.print("Digite o telefone: ");
        String telefone = sc.nextLine();
    }

    private static void opcao2(Scanner sc) {
        System.out.println("\nExecutando Opcao 2");
        // Adicione a lógica específica para a opção 2 aqui
    }

    private static void opcao3(Scanner sc) {
        System.out.println("\nExecutando Opcao 3");
        // Adicione a lógica específica para a opção 3 aqui
    }
}