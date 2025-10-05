package exercicio02;

import java.util.List;
import java.util.Scanner;

public class Estacionamento {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        String menu = """
                Digite uma opção do menu:
                1. Moto → R$ 5,00 por hora
                2. Carro → R$ 10,00 por hora
                3. Caminhão → R$ 20,00 por hora
                >>\s""";
        System.out.print(menu);
        int opcao = scan.nextInt();

        double valorDaHora = 0;
        String veiculo = "";

        while(valorDaHora == 0){
            switch (opcao){
                case 1:
                    veiculo = "Moto";
                    valorDaHora = 5.0;
                    break;
                case 2:
                    veiculo = "Carro";
                    valorDaHora = 10.0;
                    break;
                case 3:
                    veiculo = "Caminhão";
                    valorDaHora = 20.0;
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

        System.out.print("Tempo de permanência: ");
        int tempo = (int) Math.ceil(scan.nextDouble());

        int formaDePagamento = 0;
        while(!List.of(1, 2, 3).contains(formaDePagamento)){
            System.out.print("Forma de pagamento (1. dinheiro, 2. débito ou 3. crédito): ");
            formaDePagamento = scan.nextInt();
        }

        int clienteVip = 0;
        while(!List.of(1, 2).contains(clienteVip)){
            System.out.print("Cliente VIP (1. sim, 2. não): ");
            clienteVip = scan.nextInt();
        }

        double total = tempo * valorDaHora;
        double valorAPagar = total;
        String descontos = "";
        String taxa = "";
        String vip = "";
        double descontoHora = 0.1;
        double descontoDinheiro = 0.05;
        double descontoVip = 0.15;
        double taxaCredito = 0.05;

        if(clienteVip == 1){
            double desconto = valorAPagar * descontoVip;
            valorAPagar -= desconto;
            vip += "15% ("+desconto+")";
        }
        if(tempo > 5){
            double desconto = valorAPagar * descontoHora;
            valorAPagar -= desconto;
            descontos += String.format("10%% (R$%.2f)", desconto);
        }
        if(formaDePagamento == 1){
            double desconto = valorAPagar * descontoDinheiro;
            valorAPagar -= desconto;
            descontos += String.format(descontos.isEmpty() ? "5%% (R$%.2f)" : " + 5%% (R$%.2f)" , desconto);
        }else if(formaDePagamento == 3 && valorAPagar > 100){
            double acrescimo = valorAPagar * taxaCredito;
            valorAPagar += acrescimo;
            taxa = String.format("+5%% (R$%.2f)", acrescimo);
        }

        System.out.println("\n===== RECIBO =====");
        System.out.println("Veículo: " + veiculo);
        System.out.println("Permanência: " + tempo + "h");
        System.out.printf("Valor bruto: R$%.2f%n", total);
        if(!vip.isEmpty()) System.out.println("Desconto VIP: " + vip);
        if(!descontos.isEmpty()) System.out.println("Desconto: " + descontos);
        if(!taxa.isEmpty()) System.out.println("Taxa: " + taxa);
        System.out.printf("Valor final: R$%.2f%n", valorAPagar);

        scan.close();
    }
}