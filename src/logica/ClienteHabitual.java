package logica;

public class ClienteHabitual extends Persona {

    public ClienteHabitual(String nombre) {
        super(nombre);
    }

    @Override
    public String getCategoria() {
        return "Habitual";
    }

    @Override
    public double getDescuento() {
        return 0.20; // 20% discount for habitual clients
    }
}
