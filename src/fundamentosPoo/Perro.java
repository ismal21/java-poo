package fundamentosPoo;

public class Perro extends Animal implements Vacunable {

    private String raza;

    public Perro(String nombre, int edad, double peso, String raza, Dueno dueno) {
        super(nombre, edad, peso,dueno);
        this.raza = raza;
    }

    public String getRaza() {
        return raza;
    }

    @Override
    public void hacerSonido(){

        System.out.println( getNombre() + " (el " + raza + ") dice: ¡Guau, guau!");
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Raza: " + raza);

    }

    @Override
    public void vacunar() {
        System.out.println(getNombre() + " recibió su vacuna.");
    }

    public void pasearPorElParque(){
        if( this.getNivelEnergia() >50){
            System.out.println( getNombre() + " Esta corriendo por el parque");

            gastarEnergia(20);
            System.out.println("Energia restante " + getNivelEnergia() + " %");

        }else{
            System.out.println( getNombre() + " está muy cansado para pasear.");
        }
    }
}
