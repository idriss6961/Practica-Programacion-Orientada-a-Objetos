package Clases;

import java.time.LocalDate;

public class Vivienda {
    // ==================== ATRIBUTOS ====================

    private int id;
    private String nombre;
    private String ciudad;
    private String direccion;
    private int maximoHuespedes;
    private double precioPorNoche;
    private Reserva reserva1;
    private Reserva reserva2;

    // ==================== CONSTRUCTORES ====================

    public Vivienda(int id, String nombre, String ciudad, String direccion,
                    int maximoHuespedes, double precioPorNoche) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.maximoHuespedes = Math.max(1, maximoHuespedes);
        this.precioPorNoche = precioPorNoche;
    }

    // ==================== GETTERS Y SETTERS ====================

    public int getId() {
        return id;
    }

    public boolean setId(int id) {
        if (id <= 0) {
            return false;
        }
        this.id = id;
        return true;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean setNombre(String nombre) {
        if (nombre == null || nombre.equals("")) {
            return false;
        }
        this.nombre = nombre.trim();
        return true;
    }

    public String getCiudad() {
        return ciudad;
    }

    public boolean setCiudad(String ciudad) {
        if (ciudad == null || ciudad.equals("")) {
            return false;
        }
        this.ciudad = ciudad.trim();
        return true;
    }

    public String getDireccion() {
        return direccion;
    }

    public boolean setDireccion(String direccion) {
        if (direccion == null || direccion.equals("")) {
            return false;
        }
        this.direccion = direccion.trim();
        return true;
    }

    public int getMaximoHuespedes() {
        return maximoHuespedes;
    }

    public boolean setMaximoHuespedes(int maximoHuespedes) {
        if (maximoHuespedes <= 0) {
            return false;
        }
        this.maximoHuespedes = maximoHuespedes;
        return true;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public boolean setPrecioPorNoche(double precioPorNoche) {
        if (precioPorNoche < 0) {
            return false;
        }
        this.precioPorNoche = precioPorNoche;
        return true;
    }

    public Reserva getReserva1() {
        return reserva1;
    }

    public void setReserva1(Reserva reserva1) {
        this.reserva1 = reserva1;
    }

    public Reserva getReserva2() {
        return reserva2;
    }

    public void setReserva2(Reserva reserva2) {
        this.reserva2 = reserva2;
    }

    // ==================== OTROS MÉTODOS ====================

    public boolean admiteHuespedes(int numeroHuespedes) {
        return numeroHuespedes > 0 && numeroHuespedes <= this.maximoHuespedes;
    }

    public boolean estaDisponibleEnFechas(LocalDate entrada, LocalDate salida) {
        if (entrada == null || salida == null || !salida.isAfter(entrada)) {
            return false;
        }
        if (reserva1 != null && reserva1.coincideConFechas(entrada, salida)) {
            return false;
        }
        if (reserva2 != null && reserva2.coincideConFechas(entrada, salida)) {
            return false;
        }
        return true;
    }

    public boolean estaDisponibleSinContarReserva(LocalDate entrada, LocalDate salida, Reserva reservaIgnorada) {
        if (entrada == null || salida == null || !salida.isAfter(entrada)) {
            return false;
        }
        if (reserva1 != null && reserva1 != reservaIgnorada && reserva1.coincideConFechas(entrada, salida)) {
            return false;
        }
        if (reserva2 != null && reserva2 != reservaIgnorada && reserva2.coincideConFechas(entrada, salida)) {
            return false;
        }
        return true;
    }

    public boolean guardarReserva(Reserva reserva) {
        if (reserva == null) {
            return false;
        }
        if (reserva1 == null) {
            reserva1 = reserva;
            return true;
        }
        if (reserva2 == null) {
            reserva2 = reserva;
            return true;
        }
        return false;
    }

    public boolean borrarReserva(Reserva reserva) {
        if (reserva == null) {
            return false;
        }
        if (reserva1 == reserva) {
            reserva1 = null;
            return true;
        }
        if (reserva2 == reserva) {
            reserva2 = null;
            return true;
        }
        return false;
    }

    public Reserva buscarReservaPorId(int idReserva) {
        if (reserva1 != null && reserva1.getId() == idReserva) {
            return reserva1;
        }
        if (reserva2 != null && reserva2.getId() == idReserva) {
            return reserva2;
        }
        return null;
    }

    public String obtenerTextoReservas() {
        String texto = "";
        if (reserva1 != null && !reserva1.isEsBloqueoNoDisponible()) {
            texto += reserva1.toString() + "\n";
        }
        if (reserva2 != null && !reserva2.isEsBloqueoNoDisponible()) {
            texto += reserva2.toString() + "\n";
        }
        return texto.trim();
    }

    public String obtenerTextoReservasYBloqueos() {
        String texto = "";
        if (reserva1 != null) {
            texto += reserva1.toString() + "\n";
        }
        if (reserva2 != null) {
            texto += reserva2.toString() + "\n";
        }
        return texto.trim();
    }

    @Override
    public String toString() {
        String textoPrecio = (precioPorNoche == (long) precioPorNoche)
                ? ((long) precioPorNoche) + " €"
                : precioPorNoche + " €";

        return """
                === Alojamiento con ID: %d ===
                Vivienda: %s
                Ciudad: %s
                Dirección: %s
                Número de huéspedes máximo: %d
                Precio por noche: %s""".formatted(
                id,
                nombre,
                ciudad,
                direccion,
                maximoHuespedes,
                textoPrecio
        );
    }
}
