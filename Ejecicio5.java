import java.util.Scanner;

public class Ejecicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero de 5 digitos:");
        int num = sc.nextInt();

        int d1 = num/ 10000;
        int d2 = (num / 1000) % 10;
        int d3 = (num / 100) % 10;
        int d4 = (num / 10) % 10;
        int d5 = num % 10;

        System.out.println("Los digitos del numero son: " + d1 + ", " + d2 + ", " + d3 + ", " + d4 + ", " + d5);
        sc.close();
    }
}