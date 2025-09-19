import java.util.Scanner;

public class conversionTiempo {

  public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa la cantidad de segundos: ");
        int segundos = sc.nextInt();

        int horas = segundos / 3600;
        int resto = segundos % 3600;
        int minutos = resto / 60;
        int seg = resto % 60;

        System.out.println("Horas: " + horas);
        System.out.println("Minutos: " + minutos);
        System.out.println("Segundos: " + seg);

        sc.close();
    }
}
