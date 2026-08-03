import java.util.*;
public class Ejercicio25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Saludar");
        System.out.println("2. Salir");
        try {
            int op = Integer.parseInt(sc.nextLine());
            switch (op) {
                case 1: System.out.println("Hola desde el menú"); break;
                case 2: System.out.println("Programa finalizado"); break;
                default: throw new IllegalArgumentException("Opción no válida");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
