package exercicio07;

import java.util.Scanner;

public class DiarioDeClasseObjeto {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de alunos: ");
        int numAlunos = scanner.nextInt();
        System.out.println();

        Aluno[] alunos = new Aluno[numAlunos];

        for (int i = 0; i < alunos.length; i++) {

            Aluno aluno = new Aluno();

            scanner.nextLine();
            System.out.printf("Digite o nome do aluno %d: ", i+1);
            aluno.nome = scanner.nextLine();

            System.out.printf("Digite a nota do aluno %d: ", i+1);
            aluno.nota = scanner.nextDouble();

            String obs = "";
            int faixa = (int) aluno.nota / 10;

            aluno.conceito = switch (faixa) {
                case 6 -> 'D';
                case 7 -> 'C';
                case 8 -> 'B';
                case 9 -> 'A';
                case 10 -> {
                    obs = " | Aluno com nota máxima, parabéns!";
                    yield 'A';}
                default ->  {
                    obs = " | Aluno reprovado";
                    yield 'F';}
            };

            if(aluno.nota >= 60) {
                aluno.aprovado = true;
            }

            alunos[i] = aluno;
            System.out.printf("%s | Nota = %d | Conceito = %s%s", aluno.nome, (int) aluno.nota, aluno.conceito, obs);
            System.out.println("\n");

        }

        double soma = 0;
        double maior = alunos[0].nota;
        double menor = alunos[0].nota;
        int aprovados = 0;
        int reprovados = 0;

        for(Aluno aluno : alunos){
            soma += aluno.nota;
            if(aluno.nota > maior) maior = aluno.nota;
            if(aluno.nota < menor) menor = aluno.nota;
            if(aluno.aprovado){
                aprovados++;
            }else{
                reprovados++;
            }
        }

        double media = soma / alunos.length;
        System.out.println("=== RESUMO DA TURMA ===");
        System.out.println("Média geral: " + media);
        System.out.println("Maior nota: " + maior);
        System.out.println("Menor nota: " + menor);
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Reprovados: " + reprovados);

    }

}