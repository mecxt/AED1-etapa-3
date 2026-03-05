package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class Revisao {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numCidades;
        System.out.println("informe a quantidade de cidades: ");
        numCidades = teclado.nextInt();
        String cidades[] = new String[numCidades];
        double idh[] = new double[numCidades];
        int cont = 0;
        double menorIDH = 10000;
        String cidadeMenor = "";

        for (int i = 0; i < cidades.length; i++) {
            teclado.nextLine();
            System.out.print("informe a cidade: ");
            cidades[i] = teclado.nextLine();
            System.out.print("IDH: ");
            idh[i] = teclado.nextDouble();

            if (idh[i]<menorIDH) {
                menorIDH = idh[i];
                cont++;
                cidadeMenor = cidades[i];
            }
        }

        System.out.println(menorIDH);
        System.out.println(cidadeMenor);
        System.out.println("numeros=" + cont);

        teclado.close();
    }
}
