package Etapa3;

import java.util.Locale;
import java.util.Scanner;

public class felipe {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


        String nomes[] = new String[1];
        int idade[] = new int[1];

        for (int i = 0; i < nomes.length; i++) {
            System.out.println("informe seu nome");
            nomes[i] = teclado.nextLine();
            nomes[i] = nomes[i].toLowerCase();
            System.out.println("infiorme sua idade");
            idade[i] = teclado.nextInt();
        }
        for (int i = 0; i < nomes.length; i++) {
            String partes[] = nomes[i].split(" ");
            String letras[] = partes[i].split("");
            letras[0] = letras[i].toUpperCase();

            for (int i2 = 0; i2 < letras.length; i2++) {
                System.out.print(letras[i2]);
            }
            System.out.print(" ");

        }


        teclado.close();
    }
}
