package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class C012ex26 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        List<String> nomes = new ArrayList<String>();
        String nome;
        List<Double> salarios = new ArrayList<Double>();
        double salario, valorReajuste, reajuste;

        do {
            teclado.nextLine();
            System.out.println("Informe seu nome: ");
            nome = teclado.nextLine();
            if (!nome.equalsIgnoreCase("X")) {
                nomes.add(nome);
                System.out.println("informe seu salario: ");
                salario = teclado.nextDouble();
                salarios.add(salario);
            }
        } while (!nome.equalsIgnoreCase("x"));

        System.out.print("informe o indice de reajuste, salarial: ");
        valorReajuste = teclado.nextDouble();

        for (int i = 0; i < nomes.size(); i++) {
            if (salarios.get(i) < 1000) {
                reajuste = (valorReajuste / 100.0) * salarios.get(i);
                salarios.set(i, reajuste);
            }

        }
        System.out.println(salarios);
        System.out.println(nomes);


        teclado.close();
    }
}
