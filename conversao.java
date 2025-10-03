import java.util.Scanner;

public class conversao {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        //Entrada da temperatura em Celsius
        System.out.print("digite a temperatura em celsius:");
        double celsius=scanner.nextDouble();
        //conversao de fahrenheit
        double fahrenheit=(celsius*9/5)+32;
        double kelvin=celsius+273.15;

        //saida
        System.out.println("\nresultado");
        System.out.printf("temperatura em celsius:%2f%n°c%n",celsius);
        System.out.printf("temperaturaem em fahrenheit:%.2f%n°f%n",fahrenheit);
        System.out.printf("temperatura em kelvin:%.2f%n°k%n",kelvin);
        scanner.close();
    }
}

