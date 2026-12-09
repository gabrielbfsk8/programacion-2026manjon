import java.util.Scanner;

public class T5ej50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduzca la altura (5 como mínimo): ");
        int altura = Integer.parseInt(sc.nextLine());

        System.out.print("Introduzca el número de espacios entre los números (1 como mínimo): ");
        int espacios = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < altura; i++) {

            // Dibujamos el número 1
            System.out.print("*");

            // Espacios entre el 1 y el primer 5
            for (int j = 0; j < espacios; j++) {
                System.out.print(" ");
            }

            // Dibujamos el primer 5
            if (i == 0 || i == altura / 2 || i == altura - 1) {
                System.out.print("****");
            } else if (i < altura / 2) {
                System.out.print("*");
            } else {
                System.out.print("   *");
            }

            // Espacios entre los dos cincos
            for (int j = 0; j < espacios; j++) {
                System.out.print(" ");
            }

            // Dibujamos el segundo 5
            if (i == 0 || i == altura / 2 || i == altura - 1) {
                System.out.print("****");
            } else if (i < altura / 2) {
                System.out.print("*");
            } else {
                System.out.print("   *");
            }

            System.out.println();
        }

        sc.close();
    }
}
