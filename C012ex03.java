package Etapa3;
//Autor:Erik Caetano Santos
import java.util.Scanner;

public class C012ex03 {
    public static void main(String[] args) {
         Scanner teclado =new Scanner(System.in);
        int numeros[]=new int[10];

        for (int i = 0; i<numeros.length; i++) {
            System.out.println("numeros: ");
            numeros[i]=teclado.nextInt();
        }

        for (int i = 0; i <numeros.length; i++) {
            System.out.println(Math.pow(numeros[i],2));
        }

          teclado.close();



    }
}
