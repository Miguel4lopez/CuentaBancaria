import java.util.Scanner;
public class ejercisio8 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long num = 0L;
        long num1 = 0L;
    
        for (int i = 1; i < 11; i++) {
            if (i % 2 == 0) {
                num += 1;
            }
            else{
                num1 += 1;
            }
        }
        System.out.println("Hay "+num+" número pares.\n y "+num1+" números inpares.");
        in.close();
    }
}