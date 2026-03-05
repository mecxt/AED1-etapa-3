package Etapa3;
//Autor:Erik Caetano Santos
import java.util.Scanner;

public class C012ex25 {
    public static void main(String[] args) {
         Scanner teclado =new Scanner(System.in);
         String palavra;

        System.out.print("informe uma palavra: ");
        palavra=teclado.nextLine();

        String palavras[]=palavra.split(" ");

        for (int i =0;i<palavras.length;i++){
            System.out.println(palavras[i]);
        }


          teclado.close();
    }
}
