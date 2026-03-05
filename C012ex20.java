package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex20 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeros[] = new int[10], cont = 0;
        double soma = 0;


        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Informe o numero: ");
            numeros[i] = teclado.nextInt();
        }

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > numeros[numeros.length - 1]) {
                soma += numeros[i];
                cont++;
                System.out.println(numeros[i]);
            }
        }
        double media = soma / cont;
        System.out.println(media);

        teclado.close();


    }
}
