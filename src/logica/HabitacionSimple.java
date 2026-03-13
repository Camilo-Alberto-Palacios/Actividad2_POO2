package logica;

public class HabitacionSimple extends Cuarto {

    public HabitacionSimple(int id, double precioBase) {
        super(id, precioBase);
    }

    @Override
    public String getTipo() {
        return "Simple";
    }

    @Override
    public void mostrarFoto() {
        System.out.println("--- [SISTEMA] Cargando imagen de habitacion " + getTipo() + "... ---");
        System.out.println("[ Foto: O. ]");
    }
}
