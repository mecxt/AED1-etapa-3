package Etapa3;
//Autor:Erik Caetano Santos
import java.util.Scanner;
public class C012ex04 {
    public static void main(String[] args) {
        Scanner teclado =new Scanner(System.in);

        int numeros[]=new int[20];

        for (int i =0;i<20;i++){
            System.out.print("informe o numero: ");
            numeros[i]=teclado.nextInt();
        }

        for (int i=0;i<10;i++){
            System.out.println("duplas "+numeros[i] +" e"+numeros[i+10]);
        }

        teclado.close();
    }
}
