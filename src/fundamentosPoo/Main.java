package fundamentosPoo;

public class Main {
    public static void main(String[] args) {

        //composiciones
        Dueno duenoPerro = new Dueno("Carlos", "782-123-4567");

        Dueno duenoGato = new Dueno("Ana", "782-987-6543");

        Perro miperro = new Perro("Firulais", 3, 15.5, "Beagle",duenoPerro);
        miperro.hacerSonido();
        miperro.jugar(-5);
        miperro.mostrarInfo();
        miperro.pasearPorElParque();
        miperro.mostrarInfo();

        Gato migato= new Gato("Silvestre", 2, 4.2, true,duenoGato);
        migato.jugar(10);
        migato.mostrarInfo();



        //Polimorfismo

        Animal miperro1 = new Perro("Firulais", 3, 15.5, "Beagle",duenoPerro);
        Animal migato1 = new Gato("Silvestre", 2, 4.2, true,duenoGato);

        miperro1.hacerSonido();
        migato1.hacerSonido();

        miperro1.jugar(10);
        migato1.jugar(10);

        miperro1.mostrarInfo();
        migato1.mostrarInfo();

        //interface

        Vacunable perroVacunable = new Perro("Firulais", 3, 15.5, "Beagle",duenoPerro);

        Vacunable gatoVacunable = new Gato("Silvestre", 2, 4.2, true,duenoPerro);



    }
}
