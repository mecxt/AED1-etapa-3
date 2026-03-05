package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex23 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeros[] = new int[10];
        int div[] = new int[10];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("informe os numeros: ");
            numeros[i] = teclado.nextInt();
        }
        for (int i=0;i<numeros.length;i++){
            if (numeros[i]%3==0){
                div[i]=numeros[i];
            }
            System.out.println(div[i]);
        }



        teclado.close();
    }
}
