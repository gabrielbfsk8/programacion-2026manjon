import java.util.Scanner;

public class MATRICESejemplo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[][] matrizA = new int[3][3];
        int[][] matrizB = new int[3][3];
        int[][] matrizC = new int[3][3]; // Matriz para guardar el resultado

        // 1. Leer datos de matrizA
        System.out.println("Introduce los elementos de la Matriz A:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Elemento A[" + i + "][" + j + "]: ");
                matrizA[i][j] = scanner.nextInt();
            }
        }

        // 2. Leer datos de matrizB
        System.out.println("\nIntroduce los elementos de la Matriz B:");
        for (int k = 0; k < 3; k++) {
            for (int l = 0; l < 3; l++) {
                System.out.print("Elemento B[" + k + "][" + l + "]: ");
                matrizB[k][l] = scanner.nextInt();
            }
        }

        // 3. Multiplicación fila por columna (A x B)
        for (int i = 0; i < 3; i++) {         // Filas de A y C
            for (int j = 0; j < 3; j++) {     // Columnas de B y C
                for (int k = 0; k < 3; k++) { // Elementos comunes
                    matrizC[i][j] += matrizA[i][k] * matrizB[k][j];
                }
            }
        }

        // 4. Imprimir matriz resultante
        System.out.println("\nMatriz resultante (A x B):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrizC[i][j] + "\t");
            }
            System.out.println();
        }
        
        scanner.close();
    }
}
