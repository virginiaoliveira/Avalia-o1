package Ariani;

import java.util.Scanner;

public class Questao2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite e temperatura em  em Celsius: ");
        double grausCelcius = input.nextDouble();

        double Fahrenheit = (grausCelcius * 9 / 5) + 32;
        double Kelvin = (grausCelcius + 273.15);

        System.out.printf("A Temperatura em Celsios: %.2f\n" , grausCelcius);
        System.out.println("--------------------------------------");
        System.out.printf("A Temperatura em Fahrenheit: %.2f\n" , Fahrenheit);
        System.out.println("--------------------------------------");
        System.out.printf("A Temperatura em Kelvin: %.2f\n" , Kelvin);
        System.out.println("--------------------------------------");
    }
}
