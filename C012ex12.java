package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex12 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nome[] = new String[4];
        double nota[] = new double[4], notaMaior = 0;


        for (int i = 0; i < nota.length; i++) {
            teclado.nextLine();
            System.out.print("informe seu nome: ");
            nome[i] = teclado.nextLine();

            System.out.print("Informe seua nota: ");
            nota[i] = teclado.nextDouble();

            if (nota[i] >= notaMaior) {
                notaMaior = nota[i];
            }
        }

        System.out.println("alounos com a maoir nota " + notaMaior);

        for (int i = 0; i < nota.length; i++) {
            if (nota[i] == notaMaior) {
                System.out.println(nome[i]);
            }
        }
        teclado.close();
    }
}

