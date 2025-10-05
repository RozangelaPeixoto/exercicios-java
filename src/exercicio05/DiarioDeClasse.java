package exercicio05;

import java.util.Arrays;
import java.util.Scanner;

public class DiarioDeClasse {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de alunos: ");
        int alunos = scanner.nextInt();
        System.out.println();

        double[] notas = new double[alunos];

        for (int i = 0; i < notas.length; i++) {
            double nota = -1;
            do{
                System.out.printf("Digite a nota do aluno %d: ", i+1);
                nota = scanner.nextDouble();
            }while(nota < 0 || nota > 100);

            notas[i] = nota;
            String conceito = "";
            String obs = "";

            if(nota < 60){
                conceito = "F";
                obs = " | Aluno reprovado";
            } else if (nota < 69) {
                conceito = "C";
            } else if (nota < 79) {
                conceito = "C";
            } else if (nota < 89) {
                conceito = "B";
            } else if (nota <= 100) {
                conceito = "A";
                if(nota == 100) obs = " | Aluno com nota máxima, parabéns!";
            }

            System.out.printf("Aluno %d: Nota = %d | Conceito = %s%s", i+1, (int) nota, conceito, obs);
            System.out.println("\n");
        }

        System.out.println("=== RESUMO DA TURMA ===");
        System.out.println("Média geral: " + Arrays.stream(notas).average().orElse(0));
        System.out.println("Maior nota: " + (int) Arrays.stream(notas).max().orElse(0));
        System.out.println("Menor nota: " + (int) Arrays.stream(notas).min().orElse(0));
        System.out.println("Aprovados: " + Arrays.stream(notas).filter(nota -> nota >= 60).count());
        System.out.println("Reprovados: " + Arrays.stream(notas).filter(nota -> nota < 60).count());

        double soma = 0;
        double media;
        double maior = notas[0];
        double menor = notas[0];
        int aprovados = 0;
        int reprovados = 0;

        for(double nota : notas){
            soma += nota;
            if(nota > maior) maior = nota;
            if(nota < menor) menor = nota;
            if(nota >= 60) aprovados++;
            if(nota < 60) reprovados++;
        }

        media = soma / notas.length;
        System.out.println("=== RESUMO DA TURMA ===");
        System.out.println("Média geral: " + media);
        System.out.println("Maior nota: " + (int) maior);
        System.out.println("Menor nota: " + (int) menor);
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Reprovados: " + reprovados);

    }
}
