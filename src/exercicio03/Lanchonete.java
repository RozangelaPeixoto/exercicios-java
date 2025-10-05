package exercicio03;

import java.util.Scanner;

public class Lanchonete {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        String menu = """
                === CAIXA REGISTRADORA ===
                1. Refrigerante (R$ 5)
                2. Sanduíche (R$ 12)
                3. Salgadinho (R$ 7)
                0. Finalizar
                """;
        System.out.print(menu);
        int opcao;

        StringBuilder pedido = new StringBuilder();
        double valorTotal = 0;

        do{
            System.out.print("Escolha um produto: ");
            opcao = scan.nextInt();
            String produto = "";
            double valorProduto = 0;
            switch (opcao){
                case 1:
                    produto = "Refrigerante";
                    valorProduto = 5.0;
                    break;
                case 2:
                    produto = "Sanduíche";
                    valorProduto = 12.0;
                    break;
                case 3:
                    produto = "Salgadinho";
                    valorProduto = 7.0;
                    break;
                case 0:
                    continue;
                default:
                    System.out.println("Opção inválida");
                    continue;
            }
            System.out.print("Quantidade: ");
            int quantidadeProduto = scan.nextInt();
            System.out.println();

            double total = quantidadeProduto * valorProduto;
            valorTotal += total;

            pedido.append(produto).append(" | ").append(quantidadeProduto).append(" | R$").append(String.format("%.2f", total)).append("\n");

        } while(opcao != 0);

        if(valorTotal == 0) return;

        double valorParaDesconto = 50;
        double descontoAcimaDe50Reais = 0.1;
        double valorAPagar = valorTotal;
        String descontoTexto = "";

        if(valorTotal > valorParaDesconto){
            double desconto = valorAPagar * descontoAcimaDe50Reais;
            valorAPagar -= desconto;
            descontoTexto = String.format("Desconto de 10%%: R$%.2f", desconto);
        }

        System.out.println();
        System.out.println("========= RESUMO =========");
        System.out.print(pedido);
        System.out.println("==========================");
        System.out.printf("Valor bruto: R$%.2f%n", valorTotal);
        System.out.println(descontoTexto.isEmpty() ? "Sem desconto" : descontoTexto);
        System.out.printf("Valor final: R$%.2f%n", valorAPagar);

    }
}