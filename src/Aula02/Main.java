/*
    1. Pega N numero de alunos
    2. Um array pra nomes e um array pras notas
    3. No array, lê nomes, lê 3 notas e calcula média
    4. Ao final, imprime os alunos com suas respectivas médias
*/

import java.util.Scanner;

void main() {
    Scanner reader = new Scanner(System.in);
    System.out.print("Vão ser quantos alunos: ");

    int nAlunos = reader.nextInt();
    reader.nextLine(); //Bah D:

    System.out.println("Foram escolhidos "+ nAlunos + " alunos(as)");

    List<String> nomes = new ArrayList<>();
    List<Double> medias = new ArrayList<>();

    for (int i = 0; i < nAlunos; i++) {
        List<Double> notas = new ArrayList<>();

        System.out.print("Qual o nome do aluno " + i + ": ");
        String nomeAluno = reader.nextLine();
        nomes.add(nomeAluno);

        System.out.print("Qual a 1º nota do aluno " + i + ": ");
        Double nota01 = reader.nextDouble();
        notas.add(nota01);

        System.out.print("Qual a 2º nota do aluno " + i + ": ");
        Double nota02 = reader.nextDouble();
        notas.add(nota02);

        System.out.print("Qual a 3º nota do aluno " + i + ": ");
        Double nota03 = reader.nextDouble();
        notas.add(nota03);

        double soma = notas.stream().mapToDouble(Double::doubleValue).sum();
        medias.add(soma / 3);

        reader.nextLine(); //Bah D:

    }


    for (int i = 0; i < nAlunos; i++) {
        System.out.println("*******");
        System.out.println("Aluno: " + nomes.get(i));
        System.out.println("Média: " + medias.get(i));
        System.out.println("*******");
    }}

