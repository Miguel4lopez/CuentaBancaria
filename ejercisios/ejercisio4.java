import java.util.Scanner;
public class ejercisio4 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Ingrese un número.");
        String numero = in.nextLine();
        String reves = "";

        for (int i = numero.length()-1; i >= 0; i--) {
            reves += numero.charAt(i);  
        }
        System.out.println("El número "+numero+" Al revez es: "+ reves );
        in.close();
    }

}