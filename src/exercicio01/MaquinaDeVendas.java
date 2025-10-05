package exercicio01;

import java.util.Scanner;

public class MaquinaDeVendas {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        String[] produtos = new String[]{"Refrigerante", "Suco", "Água", "Sanduíche"};
        String menu = """
                Digite uma opção do menu:
                1. Refrigerante
                2. Suco
                3. Água
                4. Sanduíche
                >>\s""";
        System.out.print(menu);
        int opcao = scan.nextInt();
        double valorProduto = 0;

        while(valorProduto == 0){
            switch (opcao){
                case 1:
                    valorProduto = 5.0;
                    break;
                case 2:
                    valorProduto = 7.0;
                    break;
                case 3:
                    valorProduto = 3.0;
                    break;
                case 4:
                    valorProduto = 12.0;
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Opção inválida");
                    System.out.println("Tente novamente ou digite 0 para sair");
                    System.out.print(">> ");
                    opcao = scan.nextInt();
                    break;
            }
        }

        System.out.print("Digite a quantidade desejada: ");
        int quantidade = scan.nextInt();

        System.out.println("\n=== PEDIDO ===");
        System.out.printf("Produto selecionado: %s - R$%.2f%n", produtos[opcao - 1], valorProduto);
        System.out.println("Quantidade: " + quantidade);
        double total = valorProduto * quantidade;
        System.out.printf("Valor bruto: R$%.2f%n", total);

        double descontoAcimaDe20 = 0.1;
        double descontoAgua = 0.2;

        double valorAPagar = total;
        double desconto = 0;

        if(opcao == 3 && quantidade >= 3){
            desconto = total * descontoAgua;
            valorAPagar = total - desconto;
        }else if(total >= 20.00){
            desconto = total * descontoAcimaDe20;
            valorAPagar = total - desconto;
        }

        if(desconto > 0) { System.out.printf("Desconto aplicado: R$%.2f%n", desconto); }
        System.out.printf("Valor final a pagar: R$%.2f%n", valorAPagar);
    }
}