package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex22 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nome[] = new String[3];
        String placa[] = new String[3];

        for (int i = 0; i < nome.length; i++) {
            System.out.print("informe seu nome: ");
            nome[i] = teclado.nextLine();
            System.out.print("informe sua placa: ");
            placa[i] = teclado.nextLine();
        }
        System.out.print("Informe um nome, ou placa  para a pesquisa: ");
        String pesquisa = teclado.nextLine();
        int vaga = -1;

        for (int i = 0; i < nome.length; i++) {
            if (pesquisa.equalsIgnoreCase(nome[i]) || pesquisa.equalsIgnoreCase(placa[i])){
                vaga=i;
            }
        }

        if (vaga==-1){
            System.out.println("Nome ou placa n encontrado");
        }
        else {
            System.out.println("sua vaga é " +(vaga+1));
        }

        teclado.close();
    }
}
