package Etapa3;
//Autor:Erik Caetano Santos

import java.io.PrintStream;
import java.util.Scanner;

public class C012ex07 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nome[] = new String[50];


        double nota[] = new double[50];

        for (int i = 0; i < nome.length; i++) {
            teclado.nextLine();
            System.out.print("aluno: ");
            nome[i] = teclado.nextLine();
            System.out.print("nota: ");
            nota[i] = teclado.nextDouble();
        }

        for (int i = 0; i < nome.length; i++) {
            if (nota[i] <= 30) {
                System.out.println(nome[i] + " Conceito D");
            } else if (nota[i] > 30 && nota[i] <= 60) {
                System.out.println(nome[i] + " Conceito C");
            } else if (nota[i] > 60 && nota[i] <= 80) {
                System.out.println(nome[i] + " Conceito B");
            } else if (nota[i] > 80) {
                System.out.println(nome[i] + " Conceito A");
            }

        }


        teclado.close();
    }
}
