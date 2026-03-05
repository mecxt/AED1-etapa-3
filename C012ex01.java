package Etapa3;
//Autor: Erik Caetanpo Santos

import java.util.Scanner;

public class C012ex01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int cont = 0;
        int numero[] = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.println("informe um numero: ");
            numero[i] = teclado.nextInt();
            if (numero[i] % 5 == 0 && numero[i] % 7 == 0) {
                cont++;
            }
        }
        System.out.println(cont);


        teclado.close();

    }
}
