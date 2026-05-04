import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer numero: ");
        int a = sc.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        int b = sc.nextInt();

        System.out.print("Ingrese el tercer numero: ");
        int c = sc.nextInt();

        int suma = a+b+c;
        int producto = a*b*c;
        double promedio = suma / 3.0;

        int mayor = Math.max(a, Math.max(b, c));
        int menor = Math.min(a, Math.min(b, c));

        System.out.println("Suma: " + suma);
        System.out.println("Producto: " + producto);
        System.out.println("Promedio: " + promedio);
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
        sc.close();
    }

    
}
