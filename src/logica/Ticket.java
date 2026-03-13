package logica;

public class Ticket {
    private int numReserva;
    private Persona cliente;
    private Cuarto habitacion;
    private String fecha;
    private int noches;

    public Ticket(int numReserva, Persona cliente, Cuarto habitacion, String fecha, int noches) {
        this.numReserva = numReserva;
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.fecha = fecha;
        this.noches = noches;
    }

    public int getNumReserva() {
        return numReserva;
    }

    public void setNumReserva(int numReserva) {
        this.numReserva = numReserva;
    }

    public Persona getCliente() {
        return cliente;
    }

    public void setCliente(Persona cliente) {
        this.cliente = cliente;
    }

    public Cuarto getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(Cuarto habitacion) {
        this.habitacion = habitacion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getNoches() {
        return noches;
    }

    public void setNoches(int noches) {
        this.noches = noches;
    }
}
