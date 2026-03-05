package Etapa3;
//Autor:Erik Caetano Santos

import java.util.Scanner;

public class C012ex24 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String time[] = new String[20];
        double pontos[] = new double[20];
        double temp;
        String tempTime;


        for (int i = 0; i < time.length; i++) {
            teclado.nextLine();
            System.out.print("informe sua equipe: ");
            time[i] = teclado.nextLine();
            System.out.print("Informe os pontos: ");
            pontos[i] = teclado.nextDouble();
        }

        for (int i = 0; i < time.length - 1; i++) {
            for (int i2 = 0; i2 < time.length - 1; i2++) {
                // compora, as palavras, e se for amior imprime
                if (pontos[i2] < pontos[i2 + 1]) {
                    temp = pontos[i2];
                    pontos[i2] = pontos[i2 + 1];
                    pontos[i2 + 1] = temp;


                    tempTime = time[i2];
                    time[i2] = time[i2 + 1];
                    time[i2 + 1] = tempTime;
                }
            }
        }

        teclado.nextLine();
        System.out.print("informe o time p pesquisa: ");

        String pesquisa = teclado.nextLine();

        int pos = -1;

        for (int i = 0; i < time.length; i++) {
            if (time[i].equalsIgnoreCase(pesquisa)) {
                pos = i;
            }
        }

        String situacao="";
        if (pos >=0  && pos <= 3) {
            situacao = "Copa libertadores";
        } else if (pos <= 11) {
            situacao="Copa sul Americana";
        }else if (pos>=16&&pos<=19){
            situacao="Rebaixada";
        }

        System.out.println("o seu time está na " + (pos + 1) + " da tabela e está na "+ situacao);


        teclado.close();

    }
}
