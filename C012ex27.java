package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class C012ex27 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        List<String> enderecos = new ArrayList<String>();
        List<Double> cpfs = new ArrayList<Double>();

        String nome, resposta = "";
        double cpf, cpfPesquisa;
        int pos = -1;
        do {
            System.out.print("Informe seu cpf: ");
            cpf = teclado.nextDouble();
            if (cpf != 0) {
                teclado.nextLine();
                System.out.print("Informe seu endereço: ");
                nome = teclado.nextLine();
                enderecos.add(nome);
                cpfs.add(cpf);
            }
        } while (cpf != 0);

        System.out.print("Informe o cpf para pesquisar: ");
        cpfPesquisa = teclado.nextInt();
        teclado.nextLine();

        for (int i = 0; i < cpfs.size(); i++) {
            if (cpfs.get(i) == cpfPesquisa) {
                pos = i;
                break;
            }
        }

        if (pos >= 0) {
            System.out.println("Cpf encontrado!");
            System.out.println("Deseja alterar? ");
            resposta = teclado.nextLine();

            if (resposta.equalsIgnoreCase("sim")) {

                System.out.print("Informe o novo cpf: ");

                double novoCpf = teclado.nextDouble();
                cpfs.set(pos, novoCpf);
                System.out.println("Cpf alterado!");
            }
            if (resposta.equalsIgnoreCase("excluir")) {
                cpfs.remove(pos);
                enderecos.remove(pos);
                System.out.println("cpf removido");
            }
        }


        if (pos == -1) {
            System.out.print("cpf n encontrado, deseja incluir ele no nosso sistema??");
            String reposta2 = teclado.nextLine();
            if (reposta2.equalsIgnoreCase("sim")) {
                cpfs.add(cpfPesquisa);
                System.out.print("Precisamos agr do seu endereço: ");
                String enderecoAdd = teclado.nextLine();
                enderecos.add(enderecoAdd);
            }
        }

        for (int i = 0; i < cpfs.size() ; i++) {
            System.out.println(cpfs.get(i)+" "+enderecos.get(i));

        }
        teclado.close();
    }
}
