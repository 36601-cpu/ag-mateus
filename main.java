import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Cliente> clientes = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Saldo inicial: ");
                    double saldo = sc.nextDouble();

                    Cliente c = new Cliente(nome, idade, email, saldo);
                    clientes.add(c);
                    break;

                case 2:
                    for (Cliente cliente : clientes) {
                        System.out.println("\n" + cliente);
                    }
                    break;

                case 3:
                    System.out.print("Índice do cliente: ");
                    int iDep = sc.nextInt();
                    System.out.print("Valor: ");
                    double valorDep = sc.nextDouble();

                    clientes.get(iDep).depositar(valorDep);
                    break;

                case 4:
                    System.out.print("Índice do cliente: ");
                    int iSaq = sc.nextInt();
                    System.out.print("Valor: ");
                    double valorSaq = sc.nextDouble();

                    clientes.get(iSaq).sacar(valorSaq);
                    break;

            }

        } while (opcao != 0);

        sc.close();
    }
}