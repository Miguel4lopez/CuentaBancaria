import java.util.Scanner;
public class ejercisio5 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Ingrese un número.");
        int numero = in.nextInt();
        System.out.println("Los multiplos del 3 que se encontraron hasta el "+numero+" son: ");

        for (int i = 0; i <= numero; i++) {
            if (i%3==0 && i!= 0) {
                System.out.println(i);
            }
        }
        in.close();
    }

}