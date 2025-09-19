import java.util.Scanner;


public class eliminarDuplicados {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cuántos números quieres ingresar: ");
        int n = sc.nextInt();
        int[] arreglo = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            arreglo[i] = sc.nextInt();
        }

        System.out.println("Arreglo sin duplicados:");
        for (int i = 0; i < n; i++) {
            boolean repetido = false;
            for (int j = 0; j < i; j++) {
                if (arreglo[i] == arreglo[j]) {
                    repetido = true;
                }
            }
            if (!repetido) {
                System.out.print(arreglo[i] + " ");
            }
        }

        sc.close();
    }
}
    

