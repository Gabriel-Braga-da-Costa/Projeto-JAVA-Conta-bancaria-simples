import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        String nomeCliente = "Gabriel Braga";
        String tipoDaConta = "Corrente";
        double saldo = 2500.00;
        int escolha = 0;

        System.out.println("********************");
        System.out.println("Dados Iniciais do cliente:");
        System.out.println("\nNome do cliente: " + nomeCliente);
        System.out.println("Tipo da conta: " + tipoDaConta);
        System.out.println("Saldo da conta: " + saldo);
        System.out.println("\n********************");

        String menu = """
                Operações
                
                1 - Consultar Saldo
                2 - Transferir Valor
                3 - Receber valor
                4 - Sair
                
                Escolha uma opção:
                """;

        while (escolha != 4) {
            System.out.println(menu);
            escolha = leitor.nextInt();

            if (escolha == 1) {
                System.out.println("O saldo é: " + saldo);
            } else if (escolha == 2) {
                System.out.println("Qual valor deseja transferir: ");
                double valor = leitor.nextDouble();
                    if (valor > saldo) {
                        System.out.println("Não há saldo para transferência.");
                    } else {
                        saldo -= valor;
                        System.out.println("O valor transferido foi de: " + valor);
                        System.out.println("Saldo atualizado é: " + saldo);
                    }

            } else if (escolha == 3) {
                System.out.println("Valor recebido: ");
                double valor = leitor.nextDouble();
                saldo += valor;
                System.out.println("Saldo atualizado: " + saldo);
            } else if (escolha != 4) {
                System.out.println("Opção inválida. Tente novamente.");
            }


        }


    }
}