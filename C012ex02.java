package Etapa3;
//Autor: Erik Caetanpo Santos

import java.util.Scanner;

public class C012ex02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero[] = new int[10];
        for (int i = 0; i < numero.length; i++) {
            System.out.println("informe um numero: ");
            numero[i] = teclado.nextInt();
        }

        for (int i = 0; i < numero.length; i++) {
            if (numero[i] > 5 && numero[i] < 10) {
                System.out.println(numero[i]);
            }
        }


        teclado.close();
    }
}
