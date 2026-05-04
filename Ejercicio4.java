import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, mayor, menor;

        System.out.print("Ingrese el numero 1. ");
        num = sc.nextInt();
        mayor = menor = num;

        for (int i = 2; i <= 5; i++) {
            System.out.print("Ingrese el numero " + i + ". ");
            num = sc.nextInt();

            if (num > mayor) {
                mayor = num;
            }
            if (num < menor) {
                menor = num;
            }
        }
        System.out.println("El mayor es: " + mayor);
        System.out.println("El menor es: " + menor);

        sc.close();
    }
}
