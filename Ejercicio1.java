import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer numero:");
        double num1 = sc.nextDouble();

        System.out.print ("Ingrese el segundo numero::");
        double num2 = sc.nextDouble();

        System.out.println("Suma" + (num1 + num2));
        System.out.println("Producto:" + (num1 * num2));
            System.out.println("Diferencia:" + (num1 - num2));

        if (num2 != 0){
            System.out.println("Cociente:" + (num1 / num2));
        } else {
            System.out.println("no se puede dividir entre 0");
        }
        sc.close();
    }
}
