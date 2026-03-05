package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex11 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nome[] = new String[8], nomeMaior = "";
        double nota[] = new double[8], maionota = 0;


        for (int i = 0; i < 8; i++) {
            teclado.nextLine();
            System.out.print("informe seu nome: ");
            nome[i] = teclado.nextLine();

            System.out.print("Informe seua nota: ");
            nota[i] = teclado.nextDouble();

            if (i == 1 || nota[i] > maionota) {
                maionota = nota[i];
                nomeMaior = nome[i];
            }
        }
        System.out.println(nomeMaior);


        teclado.close();
    }
}
