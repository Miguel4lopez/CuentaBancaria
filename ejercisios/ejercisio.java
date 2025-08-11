import java.util.Scanner;
public class ejercisio {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Ingresa Una palabra. (Este programa no acepta tildes ni caracteres especiales)");
        String palabra = in.nextLine();

/*         System.out.println("Ingresa tu edad.");
*/
    int cantidad = 0;
    String vocal = "aeiou";

    for (int i = 0; i < palabra.length(); i++) {
        char letra = palabra.charAt(i);
        letra = Character.toLowerCase(letra);
        for (int x = 0; x < vocal.length(); x++) {
            char voca = vocal.charAt(x);
            voca = Character.toLowerCase(voca);
            if (letra == voca ) {
             cantidad++;
            } 
        }
    }

    System.out.println("La palabra "+palabra+" tiene "+cantidad+" vocales.");
    in.close();
}

}