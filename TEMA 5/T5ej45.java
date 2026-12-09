import java.util.Scanner;

public class T5ej45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Por favor, introduzca un número entero positivo: ");
        long numero = Long.parseLong(sc.nextLine());

        System.out.print("Introduzca la posición dentro del número: ");
        int posicion = Integer.parseInt(sc.nextLine());

        System.out.print("Introduzca el nuevo dígito: ");
        int digito = Integer.parseInt(sc.nextLine());

        long aux = numero;
        int cifras = 0;

        // Contamos las cifras
        while (aux > 0) {
            aux = aux / 10;
            cifras++;
        }

        // Calculamos la potencia de 10 correspondiente
        long potencia = 1;

        for (int i = 0; i < cifras - posicion; i++) {
            potencia = potencia * 10;
        }

        // Obtenemos el número anterior y posterior al dígito
        long anterior = numero / (potencia * 10);
        long posterior = numero % potencia;

        // Construimos el número nuevo
        long resultado = anterior * potencia * 10
                       + digito * potencia
                       + posterior;

        System.out.println("El número resultante es " + resultado);

        sc.close();
    }
}