package Etapa3;
//Autor: Erik Caetanpo Santos

import java.util.Scanner;

public class D27575A {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nome[] = new String[5],tempNomes;
        int nota[] = new int[5];
        double soma = 0;
        int temp;
        for (int i = 0; i < nome.length; i++) {

            System.out.println("informe seu nome: ");
            nome[i] = teclado.nextLine();
            System.out.println("informe sua nota: ");
            nota[i] = teclado.nextInt();
            soma += nota[i];
            teclado.nextLine();
        }
        double media = soma / 100.0;

        for (int x = 0; x < 5; x++) {

            if (nota[x] > nota[x + 1]) {
                temp = nota[x];
                nota[x] = nota[x + 1];
                nota[x + 1] = temp;

                tempNomes = nome[x];
                nome[x] = nome[x + 1];
                nome[x + 1] = tempNomes;
                if (nota[x]>media){
                    System.out.println(nome[x]);
                }
            }

        }
        teclado.close();
    }
}
