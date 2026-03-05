package Etapa3;

import java.util.Scanner;

public class C013ex11b {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int dependentes;
        double salario;

        System.out.print("informe seu salario: ");
        salario = teclado.nextDouble();
        System.out.print("Informe os dependentes: ");
        dependentes = teclado.nextInt();
        System.out.println(calcImposto(salario,dependentes));


        teclado.close();
    }

    private static double calcImposto(double salario, int dependentes) {
        double desontoDepen;
        desontoDepen = salario - (dependentes * 150);
        if (salario > 1000 && salario <= 5000) {
            return desontoDepen * (10.0 / 100);
        } else if (salario > 5000 && salario <= 10000) {
            return desontoDepen * (15.0 / 100);
        } else if (salario > 10000) {
            return desontoDepen * (20.0 / 100);
        } else {
            return 0;
        }

    }
}
