package Etapa3;
//Autor:Erik Caetano Santos
import java.util.Scanner;
public class C012ex06 {
    public static void main(String[] args) {
         Scanner teclado =new Scanner(System.in);
          String meses[]= new String[12];

          for (int i = 0; i <meses.length; i++) {
              System.out.print("infrome o mês: ");
              meses[i]=teclado.nextLine();
          }

          for (int i = meses.length-1; i >0; i--) {
              System.out.println(meses[i]);
          }



          teclado.close();
    }
}
