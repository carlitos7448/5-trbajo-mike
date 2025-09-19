import java.util.Scanner;

public class matristraspuesta {
    

      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa número de filas: ");
        int n = sc.nextInt();
        System.out.print("Ingresa número de columnas: ");
        int m = sc.nextInt();

        int[][] matriz = new int[n][m];
        System.out.println("Ingresa los elementos:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matriz traspuesta:");
        for (int j = 0; j < m; j++) {
            for (int i = 0; i < n; i++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
    

