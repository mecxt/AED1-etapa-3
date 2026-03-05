package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex14 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int bilhetes[] = new int[10], numero, pos = -1;


        for (int i = 0; i < bilhetes.length; i++) {
            System.out.print("Informe o numero do seu bilhete: ");
            bilhetes[i] = teclado.nextInt();
        }
        System.out.print("informe o numero sorteado: ");
        numero = teclado.nextInt();

        for (int i = 0; i < bilhetes.length; i++) {
            if (numero == bilhetes[i]) {
                pos = i;
            }
        }
        if (pos == -1) {
            System.out.println("Vc n foi comteplado");
        } else System.out.println("vc GANHOU com o bilhete " + (pos + 1));


        teclado.close();
    }
}
