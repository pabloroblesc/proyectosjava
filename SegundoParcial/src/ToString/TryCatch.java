/*
 * Chimaltenango 20 de septiembre de 2025
 * Programador: Pablo Robles
 * Descripcion: Ejemplo de capturador de errores 
 */
package ToString;
import java.util.Scanner;
public class TryCatch {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese un número: ");
            int numero = Integer.parseInt(sc.nextLine()); // Puede fallar

            System.out.println("✅ Número ingresado correctamente: " + numero);

        } catch (NumberFormatException e) {
            System.out.println("❌ Error: Debe ingresar un valor numérico.");
        }

        System.out.println("El programa continúa después del try-catch.");
        System.out.println("");

    }
    
    
}//Fin clase TryCatch
