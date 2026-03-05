package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex18 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeros[] = new int[10];
        double real, soma;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("informe un numero: ");
            numeros[i] = teclado.nextInt();
        }
        System.out.print("Informe um numero real: ");
        real = teclado.nextDouble();
        for (int i = 0; i < numeros.length; i++) {
            soma = numeros[i] * real;
            System.out.println(soma);
        }


        teclado.close();
    }
}
