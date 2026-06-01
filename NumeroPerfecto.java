import java.util.Scanner;
public class NumeroPerfecto {
    public static void main(String[] args) {
        int n = 28, suma = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) suma += i;
        }
        System.out.println(suma == n ? "Es perfecto" : "No es perfecto");
    }
}