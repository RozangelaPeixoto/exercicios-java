package exercicio06;

import java.util.List;
import java.util.Scanner;

public class LojaEscolar {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //variáveis dos produtos
        String[] produtos = {"Caderno", "Mochila", "Lápis", "Estojo"};
        int[] valores = {15, 120, 2, 25};
        int[] estoque = {10, 5, 50, 8};

        //variáveis do resumo do dia
        int clientes = 0;
        double totalDoDia = 0;
        int[] vendidos = new int[4];

        //loop dos clientes
        while(true){
            System.out.println("=== LOJA ESCOLAR ===");
            System.out.println("Cliente " + ++clientes);
            System.out.println();

            for (int i = 0; i < produtos.length; i++) {
                System.out.printf("%d - %s (R$ %d) | Estoque: %d%n", i+1, produtos[i], valores[i], estoque[i]);
            }
            System.out.println("0 - Finalizar compra");
            System.out.println();

            int opcao = -1;
            double valorCliente = 0;
            int quantidadeTotal = 0;
            StringBuilder resumoPedido = new StringBuilder();

            //loop do pedido do cliente
            while(true) {
                System.out.print("Escolha um produto: ");
                opcao = scanner.nextInt();

                if(opcao == 0) break;

                if(opcao < 0 || opcao > 4){
                    System.out.println("Opção inválida, tente novamente");
                    continue;
                }

                int index = opcao - 1;

                if(estoque[index] == 0) {
                    System.out.println("Produto indisponível");
                    continue;
                }
                int quantidade = 0;
                while(quantidade <= 0 || quantidade > estoque[index]){
                    if(quantidade > estoque[index]) System.out.println("Quantidade maior do que o estoque");
                    System.out.print("Quantidade: ");
                    quantidade = scanner.nextInt();
                    if(quantidade <= 0 ) System.out.println("Quantidade inválida");
                }
                System.out.println();

                quantidadeTotal += quantidade;
                estoque[index] -= quantidade;
                vendidos[index] += quantidade;
                double totalProduto = valores[index] * quantidade;
                valorCliente += totalProduto;
                resumoPedido.append("→ ").append(produtos[index])
                        .append(": ").append(quantidade).append("\n");
            }

            if(valorCliente == 0) return;

            String formaDePagamento = "";
            List<String> formasDePagamento = List.of("dinheiro", "debito", "credito");
            scanner.nextLine();
            while(!formasDePagamento.contains(formaDePagamento)){
                System.out.print("Forma de pagamento (dinheiro/débito/crédito): ");
                formaDePagamento = scanner.nextLine().toLowerCase().replace("é", "e");
            }
            System.out.println();

            //variáveis para descontos e taxas
            double totalAPagar = valorCliente;
            double valorParaDesconto = 200;
            double descontoDoValor = 0.1;
            int quantidadeParaDesconto = 5;
            double descontoDaQuantidade = 0.05;
            double valorParaTaxaCredito = 300;
            double taxaDaCompraCredito = 0.05;
            double descontos = 0;
            double acrescimo = 0;

            //calcular descontos e taxas
            if(valorCliente > valorParaDesconto){
                double desconto = totalAPagar * descontoDoValor;
                totalAPagar -= desconto;
                descontos += desconto;
            }
            if(quantidadeTotal > quantidadeParaDesconto){
                double desconto = totalAPagar * descontoDaQuantidade;
                totalAPagar -= desconto;
                descontos += desconto;
            }
            if(totalAPagar > valorParaTaxaCredito && formaDePagamento.equals("credito")){
                double taxa = totalAPagar * taxaDaCompraCredito;
                totalAPagar += taxa;
                acrescimo += taxa;
            }
            totalDoDia += totalAPagar;

            System.out.println("Produtos comprados:");
            System.out.print(resumoPedido);
            System.out.printf("Valor bruto: R$ %.2f%n", valorCliente);
            if(descontos != 0) System.out.printf("Desconto: R$ %.2f%n", descontos);
            if(acrescimo != 0) System.out.printf("Taxa: R$ %.2f%n", acrescimo);
            System.out.printf("Valor final: R$ %.2f%n", totalAPagar);

            System.out.println();
            System.out.print("Deseja atender outro cliente? (s/n): ");
            boolean novoCliente = scanner.nextLine().equalsIgnoreCase("s");
            System.out.println();
            if(!novoCliente) break;
        }

        StringBuilder relatorioEstoque = new StringBuilder();
        StringBuilder relatorioVendas = new StringBuilder();
        for (int i = 0; i < produtos.length; i++) {
            relatorioVendas.append(String.format("→ %s: %d%n", produtos[i], vendidos[i]));
            relatorioEstoque.append(String.format("→ %s: %d%n", produtos[i], estoque[i]));
        }

        System.out.println("=== RESUMO DO DIA ===");
        System.out.println("Clientes atendidos: " + clientes);
        System.out.printf("Faturamento total: R$ %.2f%n", totalDoDia);
        System.out.println("Produtos vendidos:");
        System.out.print(relatorioVendas);
        System.out.println("Estoque restante:");
        System.out.print(relatorioEstoque);

    }
}


/*
TESTES
1- compra sem produtos (cancelada)
2- código de produto inválido
3- quantidade inválida ou maior que o estoque
4- verificar estoque após a escolha do produto
5- um desconto
6- dois descontos
7- um desconto e uma taxa
8- todos
 */