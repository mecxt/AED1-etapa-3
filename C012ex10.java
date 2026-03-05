package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double nota[] = new double[8];
        String nome[] = new String[8];
        double soma = 0;
        double media;

        for (int i = 0; i < 50; i++) {
            teclado.nextLine();
            System.out.print("informe seu nome: ");
            nome[i] = teclado.nextLine();
            System.out.print("informe a nota: ");
            nota[i] = teclado.nextDouble();
            soma += nota[i];
        }
        media = soma / 50;

        for (int i = 0; i < nota.length; i++) {
            if (nota[i] > media) {
                System.out.println(nome[i]);
            }
        }


        teclado.close();
    }
}
