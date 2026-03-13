package logica;

public class HabitacionDoble extends Cuarto {

    public HabitacionDoble(int id, double precioBase) {
        super(id, precioBase);
    }

    @Override
    public String getTipo() {
        return "Doble";
    }

    @Override
    public void mostrarFoto() {
        System.out.println("--- [SISTEMA] Cargando imagen de habitacion " + getTipo() + "... ---");
        System.out.println("[ Foto: O. O. ]");
    }
}
