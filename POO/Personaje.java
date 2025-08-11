package POO;
public class Personaje {
     private String nombre;
     private Integer puntosVida;
     private Integer defensa;
     private Integer ataque;

    public Personaje(String nombre,Integer puntosVida,Integer defensa,Integer ataque){
        this.nombre = nombre;
        this.puntosVida = puntosVida;
        this.defensa = defensa;
        this.ataque = ataque;
    }
    public void mostrarInformacionPersonaje(){
        System.out.println("Nombre del personaje " + nombre);
        System.out.println("Puntos de vida del personaje " + puntosVida);
        System.out.println("Defensa del personaje " + defensa);
        System.out.println("Ataque del personaje " + ataque + "\n");
    }
    public static void main(String[] args) {
        Personaje goku = new Personaje("Goku",2000,200,30000);
        Personaje vegeta = new Personaje("Vegeta",1900,300,29000);
        
        goku.mostrarInformacionPersonaje();
        vegeta.mostrarInformacionPersonaje();
    }
}
