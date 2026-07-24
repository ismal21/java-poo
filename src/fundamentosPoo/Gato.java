package fundamentosPoo;

public class Gato extends Animal implements Vacunable {

    private boolean esDeInteriores;

    public Gato(String nombre, int edad, double peso, boolean esDeInteriores,Dueno dueno) {
        super(nombre, edad, peso,dueno);
        this.esDeInteriores = esDeInteriores;
    }

    public boolean isEsDeInteriores() {
        return esDeInteriores;
    }


    @Override
    public void hacerSonido(){
        System.out.println(getNombre() + " dice: ¡Miau!");
    }

    @Override
    public void jugar(int tiempo){
        gastarEnergia(tiempo * 2);

        System.out.println(getNombre()+ " jugó con un láser. Energía restante: " + getNivelEnergia() + " %");


    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        if (esDeInteriores) {
            System.out.println("Tipo: gato de interiores");
        } else {
            System.out.println("Tipo: gato de exteriores");
        }
    }

    @Override
    public void vacunar(){
        System.out.println( getNombre() + " recibio su vacuna felina. ");
    }
}


