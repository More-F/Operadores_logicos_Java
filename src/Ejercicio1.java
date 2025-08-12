import java.util.Scanner;
public class Ejercicio1 {
    public static void ejercicio1(){
    Scanner sc = new Scanner(System.in);
    System.out.print("Ingresa tu peso en kilogramos: ");
    double peso = sc.nextDouble();
    System.out.print("Ingresa tu altura en metros: ");
    double altura = sc.nextDouble();
    double imc = peso / (altura * altura);

    int imcEntero = (int) imc;

    System.out.println("Tu IMC es: " + imc);
    System.out.println("Tu IMC (solo parte entera) es: " + imcEntero);

    }
}

