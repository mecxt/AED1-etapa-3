package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex15 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] meses = {"janeiro", "fevereiro", "março", "abril", "maio", "junho",
            "julho", "agosto", "setembro", "outubro",
                "novembro", "dezembro"};
        String temp;
        System.out.println("meses em ordem cronologica");
        for (int i = 0; i < meses.length; i++) {
            //System.out.println(meses[i]);
        }
        System.out.println();

        for (int i = 0; i < meses.length-1; i++) {
               for (int i2 = 0; i2 < meses.length-1; i2++){
                   // compora, as palavras, e se for amior imprime
                   if (meses[i2].compareToIgnoreCase(meses[i2+1])>0){
                       temp = meses[i2];
                        meses[i2] = meses[i2+1];
                        meses[i2+1] = temp;
                   }
               }
        }
        for (int i=0;i< meses.length;i++){
            System.out.println(meses[i]);
        }
        teclado.close();
    }
}