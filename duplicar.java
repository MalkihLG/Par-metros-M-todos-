import java.util.Scanner;

public class duplicar {

    public static void duplicar(int numero) {
        numero = numero * 2;
        System.out.println("Número dentro del método: " + numero);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int repetir = 1;

        while (repetir == 1) {
            System.out.print("Ingresa un número: ");
            int numero = sc.nextInt();

            duplicar(numero); // método no retorna, solo imprime

            System.out.println("Número fuera del método: " + numero); // el número no cambia

            System.out.print("¿Quieres ingresar otro número? (1 = Sí, 0 = No): ");
            repetir = sc.nextInt();
        }

        sc.close();
    }
}

