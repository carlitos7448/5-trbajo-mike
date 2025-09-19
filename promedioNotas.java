import java.util.Scanner;

public class promedioNotas {
    
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cuántos estudiantes hay: ");
        int n = sc.nextInt();
        double[] notas = new double[n];
        double suma = 0;
        double mayor = 0;
        double menor = 5;

        for (int i = 0; i < n; i++) {
            System.out.print("Nota del estudiante " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
            suma = suma + notas[i];

            if (notas[i] > mayor) {
                mayor = notas[i];
            }
            if (notas[i] < menor) {
                menor = notas[i];
            }
        }

        double promedio = suma / n;
        System.out.println("Promedio: " + promedio);
        System.out.println("Nota más alta: " + mayor);
        System.out.println("Nota más baja: " + menor);

        sc.close();
    }
}

