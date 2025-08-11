import java.util.Scanner;

public class ejercisio1 {
    public static void main(String[] args) {

        System.out.println("Ingresa un número");
        Scanner esc = new Scanner(System.in);
        int numero = esc.nextInt();

       if (numero % 2 != 0 && numero % 5 != 0 && numero % 7 != 0 && numero % 3 != 0) {
        System.out.println("El número "+numero+" es primo.");
    }
    else{
        switch (numero) {
            case 2:
            System.out.println("El número "+numero+" es primo.");                    
            break;
            case 5:
            System.out.println("El número "+numero+" es primo.");                    
            break;
            case 7:
            System.out.println("El número "+numero+" es primo.");                    
            break;
            case 3:
            System.out.println("El número "+numero+" es primo.");                    
            break;
            default:
            System.out.println("El número "+numero+" no es primo.");
            break;
            };
        };
        esc.close();
    };
};
