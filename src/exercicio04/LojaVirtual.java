package exercicio04;

import java.util.List;
import java.util.Scanner;

public class LojaVirtual {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        String menu = """
                ===== LOJA VIRTUAL =====
                1. Camiseta → R$ 50,00
                2. Calça → R$ 120,00
                3. Tênis → R$ 200,00
                4. Boné → R$ 30,00
                0. Finalizar compra
                """;
        System.out.print(menu);

        //variáveis globais
        int opcao = -1;
        int quantidadeTotal = 0;
        double valorTotal = 0;
        StringBuilder resumoPedido = new StringBuilder();

        //loop para pegar o pedido
        while(opcao != 0){
            System.out.print("Escolha um produto: ");
            opcao = scan.nextInt();
            String produto = "";
            double valorProduto = 0;
            switch (opcao){
                case 1:
                    produto = "Camiseta";
                    valorProduto = 50;
                    break;
                case 2:
                    produto = "Calça   ";
                    valorProduto = 120;
                    break;
                case 3:
                    produto = "Tênis   ";
                    valorProduto = 200;
                    break;
                case 4:
                    produto = "Boné    ";
                    valorProduto = 30;
                    break;
                case 0:
                    continue;
                default:
                    System.out.println("Opção inválida");
                    continue;
            }

            //receber a quantidade
            System.out.print("Digite a quantidade: ");
            int quantidadeProduto = scan.nextInt();
            System.out.println();

            //calcular total e alterar as variáveis globais
            double totalProduto = quantidadeProduto * valorProduto;
            quantidadeTotal += quantidadeProduto;
            valorTotal += totalProduto;

            //montar resumo do pedido
            resumoPedido.append(produto).append(" | ")
                    .append(quantidadeProduto).append(" | R$ ")
                    .append(String.format("%.2f", totalProduto)).append("\n");

        }

        //desistir da compra sem selecionar nenhum produto
        if(valorTotal == 0) return;

        //selecionar forma de pagamento
        String formaDePagamento = "";
        List<String> formasDePagamento = List.of("dinheiro", "debito", "credito");
        scan.nextLine();
        while(!formasDePagamento.contains(formaDePagamento)){
            System.out.print("Forma de pagamento (dinheiro/débito/crédito): ");
            formaDePagamento = scan.nextLine().toLowerCase().replace("é", "e");
        }
        System.out.println();

        //variáveis para calcular valores extras
        double valorFinal = valorTotal;
        double valorParaDesconto = 300;
        double descontoDoValor = 0.15;
        int quantidadeParaDesconto = 5;
        double descontoDaQuantidade = 0.1;
        double valorParaTaxaCredito = 500;
        double taxaDaCompraCredito = 0.05;
        String descontos = "";
        String taxas = "Taxa: +5% (crédito > 500) -> não aplicado";

        //calcular descontos e taxas
        if(valorTotal > valorParaDesconto){
            double desconto = valorFinal * descontoDoValor;
            valorFinal -= desconto;
            descontos = "Desconto: 15% (acima de 300)";
        }
        if(quantidadeTotal >= quantidadeParaDesconto){
            double desconto = valorFinal * descontoDaQuantidade;
            valorFinal -= desconto;
            descontos += descontos.isEmpty() ? "Desconto: 10% (5 itens ou mais)" : " + 10% (5 itens ou mais)";
        }
        if(valorFinal > valorParaTaxaCredito && formaDePagamento.equals("credito")){
            double taxa = valorFinal * taxaDaCompraCredito;
            valorFinal += taxa;
            taxas = "Taxa: +5% (crédito > 500)";
        }

        //exibir informações
        System.out.println("======== RESUMO ========");
        System.out.print(resumoPedido);
        System.out.println("========================");
        System.out.println("Itens comprados: " + quantidadeTotal);
        System.out.printf("Valor bruto: R$ %.2f%n", valorTotal);
        if(!descontos.isEmpty()) System.out.println(descontos);
        if(formaDePagamento.equals("credito")) System.out.println(taxas);
        System.out.printf("Valor final: R$ %.2f%n", valorFinal);
    }
}