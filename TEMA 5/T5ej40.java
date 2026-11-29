import java.util.Scanner;

public class T5ej40 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Introduce una altura (impar y >= 3): ");
        int altura = s.nextInt();

        while (altura < 3 || altura % 2 == 0) {
            System.out.println("Error: el número debe ser mayor o igual a 3 e impar.");
            System.out.print("Introduce una altura (impar y >= 3): ");
            altura = s.nextInt();
        }

        for (int i = 0; i < altura; i++) {         // Recorre cada FILA (de 0 a altura - 1)
            for (int j = 0; j < altura; j++) {     // Recorre cada COLUMNA de esa fila
        
                if (j == (altura/2) - i || j == (altura/2) + i) {
                    System.out.print("*");         // Pinta carácter (sin salto de línea)
                } else {
                    System.out.print(" ");         // Pinta espacio vacío
                }
        
            }
    System.out.println();                  // Salto de línea al terminar toda la fila
}

    }
}
