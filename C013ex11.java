package Etapa3;

import java.util.Scanner;

public class C013ex11 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int dependentes;
        double salario, imposto, desontoDepen;

        System.out.print("informe seu salario: ");
        salario = teclado.nextDouble();
        System.out.print("Informe os dependentes: ");
        dependentes = teclado.nextInt();

        desontoDepen = salario - (dependentes * 150);

        if (salario > 1000 && salario <= 5000) {
            imposto = desontoDepen * (10.0 / 100);
            System.out.println(imposto);
        } else if (salario > 5000 && salario <= 10000) {
            imposto = desontoDepen * (15.0 / 100);
            System.out.println(imposto);
        } else if (salario > 10000) {
            imposto = desontoDepen * (20.0 / 100);
            System.out.println(imposto);
        } else {
            System.out.println("insento de imposto");
        }


        teclado.close();
    }
}
