import java.util.Scanner;

public class SistemaCafeTech {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        double totalVendasDia = 0.0;
        int totalPedidosRealizados = 0;
        int totalCapuccinosVendidos = 0;
        double totalDoacoesArrecadadas = 0.0;

        char continuarDia;

        System.out.println("======= SISTEMA CAFÉ TECH =======");

        
        do {
            System.out.print("\nInforme o nome do cliente: ");
            String nomeCliente = input.nextLine();
            
            double valorPedidoBruto = 0.0;
            int codigo;

            
            do {
                System.out.println("\n--- MENU DE PRODUTOS ---");
                System.out.println("1 - Café Expresso (R$ 6,00)");
                System.out.println("2 - Capuccino     (R$ 9,00)");
                System.out.println("3 - Pão de Queijo (R$ 5,00)");
                System.out.println("4 - Cookie Choc.  (R$ 12,00)");
                System.out.println("0 - Finalizar Itens do Pedido");
                System.out.print("Escolha o código: ");
                codigo = input.nextInt();

                if (codigo != 0) {
                    System.out.print("Quantidade desejada: ");
                    int qtd = input.nextInt();

                    switch (codigo) {
                        case 1:
                            valorPedidoBruto += 6.00 * qtd;
                            break;
                        case 2:
                            valorPedidoBruto += 9.00 * qtd;
                            totalCapuccinosVendidos += qtd;
                            break;
                        case 3:
                            valorPedidoBruto += 5.00 * qtd;
                            break;
                        case 4:
                            
                            if (qtd > 3) {
                                valorPedidoBruto += 10.00 * qtd;
                            } else {
                                valorPedidoBruto += 12.00 * qtd;
                            }
                            break;
                        default:
                            System.out.println("Código inválido!");
                            break;
                    }
                }
            } while (codigo != 0);

            
            double desconto = 0.0;
            if (valorPedidoBruto > 150.00) {
                desconto = valorPedidoBruto * 0.10;
            } else if (valorPedidoBruto >= 50.00) {
                desconto = valorPedidoBruto * 0.05;
            }

            double valorComDesconto = valorPedidoBruto - desconto;

            
            System.out.printf("Valor com desconto: R$ %.2f\n", valorComDesconto);
            System.out.print("Deseja doar 2% para a ONG Zero Fome? (S/N): ");
            char opcaoDoar = input.next().toUpperCase().charAt(0);

            double valorDoacao = 0.0;
            if (opcaoDoar == 'S') {
                valorDoacao = valorComDesconto * 0.02;
                totalDoacoesArrecadadas += valorDoacao;
            }

            double totalFinalCliente = valorComDesconto + valorDoacao;

            
            totalVendasDia += valorComDesconto;
            totalPedidosRealizados++;

            
            System.out.println("\n------------------------------");
            System.out.println("RESUMO DO PEDIDO: " + nomeCliente);
            System.out.printf("Valor Bruto:     R$ %.2f\n", valorPedidoBruto);
            System.out.printf("Desconto:        R$ %.2f\n", desconto);
            System.out.printf("Doação ONG:      R$ %.2f\n", valorDoacao);
            System.out.printf("TOTAL A PAGAR:   R$ %.2f\n", totalFinalCliente);
            System.out.println("------------------------------");

            System.out.print("\nDeseja registrar outro pedido hoje? (S/N): ");
            continuarDia = input.next().toUpperCase().charAt(0);
            input.nextLine(); 

        } while (continuarDia == 'S');

        
        double mediaDoacao = (totalPedidosRealizados > 0) ? totalDoacoesArrecadadas / totalPedidosRealizados : 0;

        System.out.println("\n\n" + "=".repeat(10) + " FECHAMENTO DO DIA " + "=".repeat(10));
        System.out.printf("Valor total das vendas:       R$ %.2f\n", totalVendasDia);
        System.out.println("Quantidade de pedidos:        " + totalPedidosRealizados);
        System.out.println("Quantidade de Capuccinos:     " + totalCapuccinosVendidos);
        System.out.printf("Valor médio de doações:       R$ %.2f\n", mediaDoacao);
        System.out.println("=".repeat(39));

        input.close();
    }
}