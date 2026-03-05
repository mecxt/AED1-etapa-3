package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex17 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeros[] = new int[10], cont=0;
        double soma=0, media;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("informe um numero: ");
            numeros[i] = teclado.nextInt();
        }
        for (int i=0;i<numeros.length;i++){
            if (numeros[i]%2==0){
                cont++;
                System.out.println(numeros[i]);
                soma+=numeros[i];
            }
        }
        media=soma/cont;
        System.out.println(media);


        teclado.close();

    }
}
