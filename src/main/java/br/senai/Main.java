package br.senai;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Scanner serve para ler dados do teclado
        Scanner scanner = new Scanner(System.in);

        double saldo = 0.0;
        int opcao;

        System.out.println("=== Bem-vindo ao Banco Java ===");

        // laço principal do sistema
        do {
            // Exibe o saldo atual formatado com duas casas decimais
            System.out.printf("\nSaldo atual: R$ %.2f\n", saldo);

            // mostra o menu de opções
            System.out.print("[1] Depositar, [2] Sacar ou [0] Sair: ");

            // lê a opção do teclado
            opcao = scanner.nextInt();


            if (opcao == 1) {  // depósito
                System.out.print("\nInsira o valor a ser depositado: ");
                double valorDeposito = scanner.nextDouble();
                if(valorDeposito >= 0) {
                    saldo += valorDeposito;
                    System.out.println("Depósito realizado com sucesso!");
                } else {
                    System.out.println("Não é possível depositar valor zero ou negativo.");
                }

            } else if (opcao == 2) { // saque
                System.out.print("\nInsira o valor a ser sacado: " );
                double valorSaque = scanner.nextDouble();
                if (valorSaque <= 0) {
                    System.out.println("Não é possível sacar valor zero ou negativo.");
                } else if(valorSaque <= saldo) {
                    saldo -= valorSaque;
                    System.out.println("Saque realizado com sucesso!");
                } else {
                    System.out.println("Não é possível efetuar o saque - Saldo insuficiente.");
                }

            } else if (opcao == 0) { // sair
                System.out.println("Obrigado por utilizar o Banco Java. Até logo!");

            } else { // inválido
                System.out.println("Opção inválida! Por favor, escolha uma opção entre 0 e 2.");
            }
        }while(opcao != 0);

        // fechar o leitor de teclado antes de sair
        scanner.close();
    }
}