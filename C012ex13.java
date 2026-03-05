package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex13 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nomes[] = new String[10], nome;
        int pos = -1;

        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Informe a fila: ");
            nomes[i] = teclado.nextLine();
        }

        System.out.print("Informe o nome a ser pesquisado: ");
        nome = teclado.nextLine();

        for (int i = 0; i < nomes.length; i++) {

            if (nome.equalsIgnoreCase(nomes[i])) {
                pos = i;
                break;
            }
        }
        if (pos == -1) {
            System.out.println("Essa pessoa n esta na fila");
        } else System.out.println("posiçao " + (pos + 1));


        teclado.close();
    }
}
