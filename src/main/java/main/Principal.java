package org.example;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("******************************************");
            System.out.println(" Seja bem vindo/a ao conversor de moeda =]");
            System.out.println("1) Dólar =>> Peso argentino.");
            System.out.println("2) Peso argentino =>> Dólar");
            System.out.println("3) Dólar =>> Real brasileiro.");
            System.out.println("4) Real brasileiro =>> Dólar.");
            System.out.println("5) Dólar =>> Peso colombiano.");
            System.out.println("6) Peso colombiano =>> Dólar.");
            System.out.println("7) Sair.");
            System.out.println(" Escolha uma opção válida: ");
            System.out.println("******************************************");

            int opcao = scanner.nextInt();

            try {
                double valor, convertido;
                switch (opcao) {
                    case 1:
                        System.out.println("Digite o valor que deseja converter: ");
                        valor = scanner.nextDouble();
                        convertido = Conversor.convert(valor, "USD", "ARS");
                        System.out.println("Valor de " + valor + "[USD] corresponde ao valor final de =>>> " + convertido + "[ARS]");
                        break;

                    case 2:
                        System.out.println("Digite o valor que deseja converter: ");
                        valor = scanner.nextDouble();
                        convertido = Conversor.convert(valor, "ARS", "USD");
                        System.out.println("Valor de " + valor + "[ARS] corresponde ao valor final de =>>> " + convertido + "[USD]");
                        break;

                    case 3:
                        System.out.println("Digite o valor que deseja converter: ");
                        valor = scanner.nextDouble();
                        convertido = Conversor.convert(valor, "USD", "BRL");
                        System.out.println("Valor de " + valor + " [USD] corresponde ao valor final de =>>> " + convertido + "[BRL]");
                        break;

                    case 4:
                        System.out.println("Digite o valor que deseja converter: ");
                        valor = scanner.nextDouble();
                        convertido = Conversor.convert(valor, "BRL", "USD");
                        System.out.println("Valor de " + valor + "[BRL] corresponde ao valor final de =>>> " + convertido + "[USD]");
                        break;

                    case 5:
                        System.out.println("Digite o valor que deseja converter: ");
                        valor = scanner.nextDouble();
                        convertido = Conversor.convert(valor, "USD", "COP");
                        System.out.println("Valor de " + valor + "[USD] corresponde ao valor final de =>>> " + convertido + "[CLP]");
                        break;

                    case 6:
                        System.out.println("Digite o valor que deseja converter: ");
                        valor = scanner.nextDouble();
                        convertido = Conversor.convert(valor, "COP", "USD");
                        System.out.println("Valor de " + valor + "[CLP] corresponde ao valor final de =>>> " + convertido + "[USD]");
                        break;

                    case 7:
                        System.out.println("Saindo... Obrigado por usar o conversor!");
                        running = false;
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (Exception e) {
                System.out.println("Erro ao converter: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
