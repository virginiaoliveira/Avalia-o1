package Ariani;

import java.util.Scanner;

public class Questao1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a nota 1: "); // entrada de dados
        double N1 = input.nextDouble();
        System.out.print("Digite a nota 2: "); // entrada de dados
        double N2 = input.nextDouble();
        System.out.print("Digite a nota 3: "); // entrada de dados
        double N3 = input.nextDouble();
        System.out.print("Digite a nota 4: "); // entrada de dados
        double N4 = input.nextDouble();
        System.out.print("Digite a nota 5: "); // entrada de dados
        double N5 = input.nextDouble();
        System.out.print("Digite a nota 6: "); // entrada de dados
        double N6 = input.nextDouble();
        System.out.print("Digite a nota 7: "); // entrada de dados
        double N7 = input.nextDouble();
        System.out.print("Digite a nota 8: "); // entrada de dados
        double N8 = input.nextDouble();

        double media1B = (N1 + N2)/2; // Média do 1º Bimmestre
        double media2B = (N3 + N4)/2; // Média do 1º Bimmestre
        double media3B  = (N5 + N6)/2; // Média do 1º Bimmestre
        double media4B = (N7 + N8)/2; // Média do 1º Bimmestre
        double media1S= (media1B+ media2B)/2; //Média 1º Semestre
        double media2S= (media3B+ media4B)/2; //Média 2º Semestre
        double mediafinal= (media1S + media2S)/2;


        System.out.println("--------------------------------------");
        System.out.printf("Média 1º bimestre é: %.2f\n", media1B);
        System.out.printf("Média 2º bimestre é: %.2f\n" , media2B);
        System.out.printf("Média 1ºSemestre é:%.2f\n", media1S);
        System.out.println("--------------------------------------");
        System.out.printf("Média 3º bimestre é: %.2f\n" , media3B);
        System.out.printf("Média 4º bimestre é: %.2f\n", media4B);
        System.out.printf("Média 2º Semestre é: %.2f\n", media2S);
        System.out.println("--------------------------------------");
        System.out.printf("A média final é: %.2f\n" , mediafinal);
        System.out.println("--------------------------------------");
    }
}
