package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex19 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeros1[] = new int[10], invertido[] = new int[10];

        for (int i = 0; i < numeros1.length; i++) {
            System.out.println("numeros: ");
            numeros1[i] = teclado.nextInt();
        }
        //int cont = 0;
        //invertido, o vetor com o auxilio do contador, para q ele ocupe as posiçoes 0, pq se fosse o i ele ia começar do fim.
        for (int i = numeros1.length - 1; i >= 0; i--) {
            invertido[Math.abs(i-9)] = numeros1[i];
            //pega o valor absoluto Math. abs,
           // cont++;
        }
        for (int i = 0; i < numeros1.length; i++) {
            System.out.println(invertido[i]);
        }



        teclado.close();


    }
}
