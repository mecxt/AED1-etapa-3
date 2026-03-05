package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex08 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeros[] = new int[20];
        double soma;

        for (int i = 0; i < 20; i++) {
            System.out.print("informe o numero: ");
            numeros[i] = teclado.nextInt();
        }
        for (int i = 0; i < 20; i++) {
            soma = numeros[i] + numeros[i + 10];
            System.out.println(soma);
        }
        teclado.close();
    }
}
