import java.util.Scanner;
public class SerieExponencial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = 2, n = 5; // Ejemplo
        double suma = 1;
        for (int i = 1; i <= n; i++) {
            suma += Math.pow(x, i);
        }
        System.out.println("Resultado: " + suma);
    }
}