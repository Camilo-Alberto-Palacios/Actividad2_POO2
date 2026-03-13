package logica;

public abstract class Persona {
    private String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Abstract method to force subclasses to define their category and provide discounts if applicable
    public abstract String getCategoria();
    public abstract double getDescuento();
}
