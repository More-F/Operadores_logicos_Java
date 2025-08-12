import java.util.Scanner;

class Ejercicio3 {
    public static void ejercicio3() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la edad de la primera persona: ");
        int edad1 = sc.nextInt();

        System.out.print("Ingrese la edad de la segunda persona: ");
        int edad2 = sc.nextInt();

        boolean ambasMayores18 = (edad1 > 18) && (edad2 > 18);
        boolean ambasMenores30 = (edad1 < 30) && (edad2 < 30);
        boolean algunaMayor50 = (edad1 > 50) || (edad2 > 50);


        System.out.println("Resultados de la verificación");
        System.out.println("¿Ambas personas son mayores de 18 años?: " + ambasMayores18);
        System.out.println("¿Ambas personas son menores de 30 años?: " + ambasMenores30);
        System.out.println("¿Alguna persona es mayor de 50 años?: " + algunaMayor50);

    }
}
