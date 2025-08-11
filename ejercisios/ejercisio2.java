import java.util.Scanner;

public class ejercisio2 {
    public static void main(String[] args) {
        System.out.println("Ingresa un número");
        Scanner in = new Scanner(System.in);
        String numero = in.nextLine();
        Long contador = 0L;
        for (int i = 0; i < numero.length(); i++) {
            contador++;
        }
        System.out.println("El numero "+ numero + " tiene: "+contador+" digitos.");
        in.close();
    }
}
