package logica;

public class ClienteEsporadico extends Persona {

    public ClienteEsporadico(String nombre) {
        super(nombre);
    }

    @Override
    public String getCategoria() {
        return "Esporadico";
    }

    @Override
    public double getDescuento() {
        return 0.0; // No discount for sporadic clients
    }
}
