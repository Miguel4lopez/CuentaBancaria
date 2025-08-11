import java.util.Scanner;
public class ejercisio7 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Ingrese un número.");
        int numero = in.nextInt();
        long num = 0L;
        long num1 = 1L;
    
        for (int i = 0; i < numero; i++) {
            Long mientras = num + num1;
            if (num == 0) {
                System.out.println(num+"\n"+num1);
                i += 2;
            }
            num =num1;
            num1 = mientras;
            System.out.println(mientras);
        }
        in.close();
    }
}