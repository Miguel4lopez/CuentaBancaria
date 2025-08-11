import java.util.Scanner;
public class ejercisio6 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Ingrese un número.");
        int numero = in.nextInt();
        Long perfecto = 0L;
    
        for (int i = 1; i < numero; i++) {
            if (numero%i==0) {
                perfecto+=i;
            }
        }
        if (numero==perfecto) {
            System.out.println("El número " + numero+ " es perfecto.");
        }else{
            System.out.println("El número " + numero+ " no es perfecto.");
        }
        in.close();
    }
}