//Autor:Erik Caetano Santos
package Etapa3;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class C012ex28 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        List<String> nomes = new ArrayList<String>();
        List<Double> registros = new ArrayList<Double>();
        String nome, tempNomes;
        double registro, tempReg;

        do {
            teclado.nextLine();
            System.out.print("Informe seu nome: ");
            nome = teclado.nextLine();
            nomes.add(nome);
            if (!nome.equalsIgnoreCase("nada")) {
                System.out.print("informe seu registro: ");
                registro = teclado.nextDouble();
                registros.add(registro);
            }
        } while (!nome.equalsIgnoreCase("nada"));

        for (int i = 0; i < nomes.size() - 1; i++) {
            for (int i2 = 0; i2 < nomes.size() - 1; i2++) {
                // compora, as palavras, e se for amior imprime
                if (nomes.get(i2).compareToIgnoreCase(nomes.get(i2)) > 0) {

                    tempNomes = nomes.get(i2);
                    nomes.set(i2, nomes.get(i2 + 1));
                    nomes.set(i2 + 1, tempNomes);

                    tempReg = registros.get(i2);
                    registros.set(i2, registros.get(i2 + 1));
                    registros.set(i2 + 1, tempReg);


                }
            }
        }
        System.out.print("informe um nome p pesquisa: ");
        String nomePes = teclado.nextLine();

        int pos = -1;

        for (int i = 0; i < nomes.size() - 1; i++) {
            if (nomePes.equalsIgnoreCase(nomes.get(i))) {
                pos = i;
            }

        }
        if (pos == -1) {
            System.out.println("nome n encontrado");
        } else {
            System.out.println("A posiçao dele é " + (pos + 1));
        }

        teclado.close();
    }
}
