package logica;

public abstract class Cuarto {
    private int id;
    private double precioBase;

    public Cuarto(int id, double precioBase) {
        this.id = id;
        this.precioBase = precioBase;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    // Abstract methods to be implemented by specific room types
    public abstract String getTipo();
    public abstract void mostrarFoto();
}
