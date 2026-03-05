package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex09 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeros[] = new int[10];
        double soma = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("informe um numero: ");
            numeros[i] = teclado.nextInt();
            soma += numeros[i];
        }
        for (int i = 0; i < 10; i++) {
            if (soma%numeros[i]==0){
                System.out.println(numeros[i]);
            }
        }


        teclado.close();
    }
}
