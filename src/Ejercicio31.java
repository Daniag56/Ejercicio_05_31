import java.util.Scanner;

public class Ejercicio31 {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Introduzca la altura que quiera que tenga la L: ");
            int altura = sc.nextInt();
            
            for (int i = 1; i < altura; i++) {
                System.out.println("*");
            }
              for (int j = 0; j < (altura/2)+1; j++) {
                    System.out.print("*");
                }
        }
    }
}
