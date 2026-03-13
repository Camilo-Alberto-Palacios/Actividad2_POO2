package logica;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // CONFIGURACIÓN INICIAL (ADMIN) - Usando Herencia
        Cuarto h1 = new HabitacionSimple(101, 50000);

        System.out.println(">>> BIENVENIDO AL SISTEMA DEL HOTEL <<<");

        // OPERACIÓN DE RECEPCIÓN: Consultar precio y foto
        System.out.println("\n--- CONSULTA DE HABITACION ---");
        h1.mostrarFoto();
        System.out.println("Tipo: " + h1.getTipo() + " | Precio: $" + h1.getPrecioBase());

        // OPERACIÓN: Reservar
        System.out.println("\n--- CREAR NUEVA RESERVA ---");
        System.out.print("Nombre Cliente: ");
        String nom = teclado.nextLine();
        System.out.print("Categoria (Habitual/Esporadico): ");
        String cat = teclado.nextLine();

        // Polimorfismo: Dependiendo de lo que escriba, creamos un hijo u otro.
        Persona p;
        if (cat.equalsIgnoreCase("Habitual")) {
            p = new ClienteHabitual(nom);
        } else {
            p = new ClienteEsporadico(nom);
        }

        System.out.print("Fecha de inicio (DD/MM/AAAA): ");
        String fecha = teclado.nextLine();
        System.out.print("Cantidad de noches: ");
        int noches = teclado.nextInt();

        Ticket miReserva = new Ticket(555, p, h1, fecha, noches);

        // OPERACIÓN: Preguntar precio total usando Polimorfismo
        double total = h1.getPrecioBase() * noches;
        // El descuento ya viene de la clase, el Main no necesita saber cuánto es.
        double descuento = p.getDescuento();
        total -= (total * descuento);

        System.out.println("\n>>> RESERVA CONFIRMADA <<<");
        System.out.println("Ticket #" + miReserva.getNumReserva() + " | Cliente: " + p.getNombre() + " ("
                + p.getCategoria() + ")");
        System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
        System.out.println("Total a pagar: $" + total);

        // OPERACIÓN DE ADMIN: Ganancias mes (30 días)
        System.out.println("\n--- PANEL DE ADMINISTRADOR ---");
        double gananciasMes = total * 10; // Ejemplo: suponiendo 10 reservas iguales
        System.out.println("Proyeccion de ganancias mensuales (30 dias): $" + gananciasMes);

        teclado.close();
    }
}