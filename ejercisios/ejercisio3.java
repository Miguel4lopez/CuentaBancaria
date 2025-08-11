import java.util.Scanner;
public class ejercisio3 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Ingresa un número");
        String numero = in.nextLine();

        Long total = 0L;

        for (int i = 0; i < numero.length(); i++) {
            char letra = (numero.charAt(i));
            int digito = letra - '0';
            total += digito; 
        }
        System.out.println("La suma de los digitos del número "+numero+" es: "+total);
        in.close();
    }

}