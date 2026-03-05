package Etapa3;

import java.util.Scanner;

public class C012ex16 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nomes[] = new String[100], estado[] = new String[100], tempNome, tempEstado;
        int populacao[] = new int[100], temp;


        for (int i = 0; i < nomes.length; i++) {
            teclado.nextLine();
            System.out.print("informe seu nome: ");
            nomes[i] = teclado.nextLine();
            System.out.print("informe seu estado: ");
            estado[i] = teclado.nextLine();
            System.out.print("informe a populaçao: ");
            populacao[i] = teclado.nextInt();
        }

        for (int i = 0; i < populacao.length - 1; i++) {
            for (int i2 = 0; i2 < populacao.length - 1; i2++) {
                if (populacao[i2] < (populacao[i2 + 1])) {

                    temp = populacao[i2];
                    populacao[i2] = populacao[i2 + 1];
                    populacao[i2 + 1] = temp;

                    tempNome = nomes[i2];
                    nomes[i2] = nomes[i2 + 1];
                    nomes[i2 + 1] = tempNome;

                    tempEstado = estado[i2];
                    estado[i2] = estado[i2 + 1];
                    estado[i2 + 1] = tempEstado;
                }
            }
        }
        for (int i = 0; i <= 10; i++) {
            System.out.print(nomes[i] + " " + estado[i]+ " " + populacao[i]+"\n");

        }
        teclado.close();
    }
}
