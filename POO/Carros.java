package POO;
import java.lang.ProcessHandle.Info;
import java.util.Scanner;

public class Carros {
    String placa;
    String marca;
    String color;
    Integer id;
    String tipo;
    Integer km;

    public Carros(String placa,String marca,String color,Integer id,String tipo, Integer km){
        this.placa = placa;
        this.marca = marca;
        this.color = color;
        this.id = id;
        this.tipo = tipo;
        this.km = km;
    }
    public void arrancar(){
        km = +1;
        System.out.println("Esta Iniciando su viaje \n Kilometros recorridos: " + km);        
    }
    public void info(){
        System.out.println(placa);        
    }
    public void color(){
        km = 1;
        System.out.println("Esta Iniciando su viaje \n Kilometros recorridos: " + km);        
    }
    public void destino(){
        arrancar();
        Scanner in = new Scanner(System.in);
        System.out.println("Ingrese la distancia a recorrer.");
        int distancia = in.nextInt();
        km += distancia;
        System.out.println("La distancia total \n que recorrio fue: " + km);        
    }
    public static void main(String[] args) {
        
        Carros ferrari = new Carros("placa","marca","color",1,"deportivo",0);
        
        int op;
        do {
           
            Scanner in = new Scanner(System.in);
            System.out.println("Ingrese una opción.\n1. Arrancar \n2. Marcar destino\n3. cambiar color al carro.\n4. Ver la info");
            int di = in.nextInt();
            op=di;
            switch (di) {
                case 1:
                ferrari.arrancar();
                    break;
                case 2:
                ferrari.destino();
                    break;
                case 3:
                ferrari.color();
                    break;
                case 4:
                ferrari.info();
                    break;
                default:
                System.out.println("Bye, sapo.");
                break;
            }
        } while (op != 0);
    }
    
}