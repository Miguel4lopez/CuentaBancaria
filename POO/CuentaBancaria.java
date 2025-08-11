package POO;
import java.util.ArrayList;
import java.util.Scanner;

public class CuentaBancaria {
    String titular;
    Integer numeroCuenta;
    Integer saldo;
    String titularT;
    Integer numeroCuentaT;
    Integer saldoT;

    public static Scanner in = new Scanner(System.in);
    ArrayList<String> historial = new ArrayList<>();       

    public CuentaBancaria(String titular, Integer numeroCuenta, Integer saldo,String titularT, Integer numeroCuentaT, Integer saldoT){
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titularT = titularT;
        this.numeroCuentaT = numeroCuentaT;
        this.saldoT = saldoT;
    }
    public void inicio(){
        System.out.println("Ingrese los datos de su cuenta");
        System.out.println("Titular:");
        titular = in.nextLine();  
        System.out.println("Número de la cuenta:");
        numeroCuenta = in.nextInt();  
        System.out.println("Saldo:");
        saldo = in.nextInt();  
    }
    public void Depositar() {
        int di;
        do {
            System.out.println("Ingrese el monto que desea depositar:\n");
            di = in.nextInt();
            if (di>0) {
                saldo+=di;
                historial.add("\n Deposito :"+saldo);
                System.out.println("Saldo actualizado:"+ saldo+"\n");
            }else{
                System.out.println("Ingrese una cantidad valida\n");
            }
        } while (di<0);
    }    
    private void Retirar() {
        System.out.println("Ingrese el monto que desea retirar:\n");
        int di = in.nextInt();
        if (di <= saldo) {
            saldo-=di;
            historial.add("\n Retiro de: $"+di);
            System.out.println("Saldo actualizado:"+ saldo+"\n");
        }else{
            System.out.println("Saldo insuficiente");
        }
    }
    private void Transferir() {
        in.nextLine();
        System.out.print("Titular destino: ");
        titularT = in.nextLine();
        System.out.print("Número cuenta destino: ");
        numeroCuentaT = in.nextInt();
        System.out.println("Ingrese el monto que desea enviar:\n");
        int di = in.nextInt();
        if (di <= saldo) {
            saldo-=di;
            historial.add("\n Tranferencia de: $"+di);
            System.out.println("Saldo actualizado:"+ saldo+"\n");
        }else{
            System.out.println("Saldo insuficiente");
        }
    }
    private void historial() {
        System.out.println("\nHistorial de transacciones:");
        if (historial.isEmpty()) {
            System.out.println("No hay transacciones registradas.");
        } else {
            for (String registro : historial) {
                System.out.println(registro);
            }
        }
    }
    public static void main(String[] args) {

        CuentaBancaria Usuario1 = new CuentaBancaria(null,null,null,null,null,null);
        Usuario1.inicio();
        
        Integer op;
        do {
            System.out.println("-----CUENTA---- \n \n"+Usuario1.titular+"\n"+Usuario1.numeroCuenta+"\n"+Usuario1.saldo+"\n");
            System.out.println("Ingrese una opción.\n1. Depositar \n2. Retirar\n3. Transferir\n4. Ver historial \n0. Para salir");
            int di = in.nextInt();
            op=di;
            switch (op) {
                case 1:
                    Usuario1.Depositar();
                    break;
                case 2:
                    Usuario1.Retirar();
                    break;
                case 3:
                    Usuario1.Transferir();
                    break;
                case 4:
                    Usuario1.historial();
                    break;
                case 0:
                System.out.println("Saliendo... ");
                    break;
                default:
                System.out.println("Ingrese una opcion valida.");
                    break;
            }
        } while (op != 0);
    }

}
