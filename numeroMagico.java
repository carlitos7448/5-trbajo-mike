import java.util.Scanner;

public class numeroMagico {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa un número: ");
        int num = sc.nextInt();

        int suma = num;
        while (suma > 9) {
            int temp = 0;
            while (suma > 0) {
                temp = temp + (suma % 10);
                suma = suma / 10;
            }
            suma = temp;
        }

        if (suma == 1) {
            System.out.println("si es un número mágico");
        } else {
            System.out.println("No es un número mágico");
        }
            sc.close();
    }
}
    

