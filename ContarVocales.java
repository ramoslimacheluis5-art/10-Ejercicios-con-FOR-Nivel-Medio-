public class ContarVocales {
    public static void main(String[] args) {
        String texto = "programacion";
        int contador = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = Character.toLowerCase(texto.charAt(i));
            if ("aeiou".indexOf(c) != -1) contador++;
        }
        System.out.println("Vocales: " + contador);
    }
}