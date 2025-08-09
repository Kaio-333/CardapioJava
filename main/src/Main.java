import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner c = new Scanner(System.in);

        String[] itens = {"1. Cheeseburger - R$20.00",
                "2. Cheesebacon - R$25.00",
                "3. Super Burger - R$30.00",
                "4. Coca-Cola - R$4.99",
                "0. Sair"};
        double[] precos = {20.00, 25.00, 30.00, 4.99};

        int[] notas = {200, 100, 50, 20, 10, 5, 2};
        int[] moedas = {50, 25, 10, 5, 1};

        while (true) {
            System.out.println("Olá, deseja fazer um pedido?");
            System.out.println("1 - Fazer Pedido" +
                    "\n0 - Sair\n");
            int escolha = c.nextInt();
            if (escolha == 1) {
                Scanner n = new Scanner(System.in);
                System.out.println("Ok! Me diga seu nome por favor:");
                String nome = n.next();
                double total = 0;
                int opcao = 0;
                String pedido = "";

                do {
                    System.out.println("---CARDÁPIO---\n");
                    for (String item : itens) {
                        System.out.println(item);
                    }
                    System.out.print("Escolha uma opção: ");
                    Scanner x = new Scanner(System.in);
                    opcao = x.nextInt();

                    if (opcao >= 1 && opcao <= 4) {
                        total += precos[opcao - 1];
                        pedido += itens[opcao - 1] + "\n";
                        System.out.println("Você adicionou: " + itens[opcao - 1]);
                    } else if (opcao == 0) {
                        System.out.println("Finalizando pedido...");
                    } else {
                        System.out.println("Opção inválida. Tente novamente.");
                    }
                } while (opcao != 0);

                double taxa = 0.1;
                System.out.println("Muito obrigado, aqui está sua nota fiscal: \n");
                System.out.println("Muito obrigado! " + nome);
                System.out.println("--- Itens do Pedido ---");
                System.out.print(pedido);
                System.out.println("Taxa de Serviço = 10%");
                total = total + (total * taxa);
                System.out.printf("Total do pedido: R$ %.2f%n", total);
                System.out.println("Obrigado por visitar nosso restaurante!");
            } else if (escolha == 0) {
                System.out.println("Saindo... Até logo!");
                break;
            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}
