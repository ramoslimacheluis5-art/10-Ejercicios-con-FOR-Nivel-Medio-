public class ContadorPrimos {
    public static void main(String[] args) {
        int limite = 50, contador = 0;
        for (int n = 2; n <= limite; n++) {
            boolean esPrimo = true;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) { esPrimo = false; break; }
            }
            if (esPrimo) contador++;
        }
        System.out.println("Primos hasta " + limite + ": " + contador);
    }
}