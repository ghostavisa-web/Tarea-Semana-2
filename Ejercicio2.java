import java.util.Scanner;
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer numero:");
        int num1 = sc.nextInt();

        System.out.print("Ingrese el segundo numero:");
        int num2 = sc.nextInt();

        if (num1 > num2){
            System.out.println(num1 + " es mas grande");
        } else if (num2 > num1){
            System.out.println(num2 + " es mas grande");
        } else {
            System.out.println("Los numeros son iguales");
        }
        sc.close();
        }
        }
