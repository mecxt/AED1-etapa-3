package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex21 {
    public static void main(String[] args) {
        int numeros[] = new int[20];
        int numerosOrd[] = new int[20];
        Scanner teclado = new Scanner(System.in);

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Informe um numero: ");
            numeros[i] = teclado.nextInt();
        }
        for (int i = 0; i < numeros.length; i++) {

            if (i % 2 != 0) {
                numerosOrd[i] = numeros[i];
            } else {
                numerosOrd[i+9] = numeros[i];
            }
        }
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numerosOrd[i]);
            System.out.println();
        }

        teclado.close();

    }
}
