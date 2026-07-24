package fundamentosPoo;

public abstract class Animal {

    private String nombre;
    private int edad;
    private double peso;
    private int nivelEnergia;

    // Composición: Animal tiene un dueño.
    private Dueno dueno;



    public Animal(String nombre, int edad, double peso,Dueno dueno) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.nivelEnergia = 100;
        this.dueno = dueno;
    }


    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public int getNivelEnergia() {
        return nivelEnergia;
    }


    // Método abstracto: no tiene cuerpo.
    // Cada clase hija debe implementarlo.
    public abstract  void hacerSonido();

    public void mostrarInfo(){
        System.out.println("--- Perfil de " + nombre + " ---");
        System.out.println("Edad: " + edad + " años | Peso: " + peso + " kg | Energía: "  + "%");
        dueno.mostrarInfo();
    }


    public void jugar (int tiempo){
        gastarEnergia(tiempo);
        System.out.println(nombre + " Jugo un rato. Energia restante " + nivelEnergia + " %");
    }

    protected  void gastarEnergia(int cantidad){
        if (cantidad <= 0){
            System.out.println("La cantidad de energía debe ser mayor que cero.");
            return;
        }

        nivelEnergia -= cantidad;

        if (nivelEnergia < 0){
            nivelEnergia = 0 ;
        }
    }








}
