package Clases;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Reserva {
    // ==================== ATRIBUTOS ====================

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private int id;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private long numeroNoches;
    private int numeroHuespedes;
    private double precioPorNoche;
    private double precioTotal;
    private boolean esBloqueoNoDisponible;

    // ==================== CONSTRUCTORES ====================

    public Reserva(int id, LocalDate fechaEntrada, LocalDate fechaSalida,
                   int numeroHuespedes, double precioPorNoche, boolean esBloqueoNoDisponible) {
        this.id = id;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.esBloqueoNoDisponible = esBloqueoNoDisponible;

        if (esBloqueoNoDisponible) {
            this.numeroHuespedes = 0;
            this.precioPorNoche = 0.0;
            this.precioTotal = 0.0;
        } else {
            if (numeroHuespedes < 1) {
                this.numeroHuespedes = 1;
            } else {
                this.numeroHuespedes = numeroHuespedes;
            }
            if (precioPorNoche < 0) {
                this.precioPorNoche = 0.0;
            } else {
                this.precioPorNoche = precioPorNoche;
            }
        }

        if (fechaEntrada != null && fechaSalida != null && fechaSalida.isAfter(fechaEntrada)) {
            this.numeroNoches = ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
        } else {
            this.numeroNoches = 0;
        }

        if (!esBloqueoNoDisponible) {
            this.precioTotal = this.numeroNoches * this.precioPorNoche;
        }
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

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public boolean setFechaEntrada(LocalDate fechaEntrada) {
        if (fechaEntrada == null) {
            return false;
        }
        if (this.fechaSalida != null && !this.fechaSalida.isAfter(fechaEntrada)) {
            return false;
        }
        this.fechaEntrada = fechaEntrada;
        if (this.fechaSalida != null && this.fechaSalida.isAfter(this.fechaEntrada)) {
            this.numeroNoches = ChronoUnit.DAYS.between(this.fechaEntrada, this.fechaSalida);
        } else {
            this.numeroNoches = 0;
        }
        if (esBloqueoNoDisponible) {
            this.precioTotal = 0.0;
        } else {
            this.precioTotal = this.numeroNoches * this.precioPorNoche;
        }
        return true;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public boolean setFechaSalida(LocalDate fechaSalida) {
        if (fechaSalida == null) {
            return false;
        }
        if (this.fechaEntrada != null && !fechaSalida.isAfter(this.fechaEntrada)) {
            return false;
        }
        this.fechaSalida = fechaSalida;
        if (this.fechaEntrada != null && this.fechaSalida.isAfter(this.fechaEntrada)) {
            this.numeroNoches = ChronoUnit.DAYS.between(this.fechaEntrada, this.fechaSalida);
        } else {
            this.numeroNoches = 0;
        }
        if (esBloqueoNoDisponible) {
            this.precioTotal = 0.0;
        } else {
            this.precioTotal = this.numeroNoches * this.precioPorNoche;
        }
        return true;
    }

    public long getNumeroNoches() {
        return numeroNoches;
    }

    public int getNumeroHuespedes() {
        return numeroHuespedes;
    }

    public boolean setNumeroHuespedes(int numeroHuespedes) {
        if (esBloqueoNoDisponible || numeroHuespedes <= 0) {
            return false;
        }
        this.numeroHuespedes = numeroHuespedes;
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
        if (esBloqueoNoDisponible) {
            this.precioTotal = 0.0;
        } else {
            this.precioTotal = this.numeroNoches * this.precioPorNoche;
        }
        return true;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public boolean isEsBloqueoNoDisponible() {
        return esBloqueoNoDisponible;
    }

    public void setEsBloqueoNoDisponible(boolean esBloqueoNoDisponible) {
        this.esBloqueoNoDisponible = esBloqueoNoDisponible;
        if (esBloqueoNoDisponible) {
            this.numeroHuespedes = 0;
            this.precioPorNoche = 0.0;
            this.precioTotal = 0.0;
        } else {
            this.precioTotal = this.numeroNoches * this.precioPorNoche;
        }
    }

    // ==================== OTROS MÉTODOS ====================

    public boolean coincideConFechas(LocalDate entradaBuscada, LocalDate salidaBuscada) {
        if (entradaBuscada == null || salidaBuscada == null || fechaEntrada == null || fechaSalida == null) {
            return false;
        }
        if (!salidaBuscada.isAfter(entradaBuscada) || !fechaSalida.isAfter(fechaEntrada)) {
            return false;
        }
        return !entradaBuscada.isAfter(this.fechaSalida) && !salidaBuscada.isBefore(this.fechaEntrada);
    }

    public boolean cambiarFechasYHuespedes(LocalDate nuevaEntrada, LocalDate nuevaSalida, int nuevosHuespedes) {
        if (esBloqueoNoDisponible || nuevaEntrada == null || nuevaSalida == null
                || !nuevaSalida.isAfter(nuevaEntrada) || nuevosHuespedes <= 0) {
            return false;
        }
        this.fechaEntrada = nuevaEntrada;
        this.fechaSalida = nuevaSalida;
        this.numeroHuespedes = nuevosHuespedes;
        if (this.fechaEntrada != null && this.fechaSalida != null && this.fechaSalida.isAfter(this.fechaEntrada)) {
            this.numeroNoches = ChronoUnit.DAYS.between(this.fechaEntrada, this.fechaSalida);
        } else {
            this.numeroNoches = 0;
        }
        this.precioTotal = this.numeroNoches * this.precioPorNoche;
        return true;
    }

    private String escribirPrecioEnEuros(double cantidad) {
        if (cantidad == (int) cantidad) {
            return ((int) cantidad) + " €";
        }
        return cantidad + " €";
    }

    @Override
    public String toString() {
        String textoEntrada = (fechaEntrada != null) ? fechaEntrada.format(FORMATO_FECHA) : "Sin fecha";
        String textoSalida = (fechaSalida != null) ? fechaSalida.format(FORMATO_FECHA) : "Sin fecha";

        if (esBloqueoNoDisponible) {
            return """
                    === Periodo no disponible con ID: %d ===
                    Entrada: %s
                    Salida: %s
                    Noches: %d""".formatted(id, textoEntrada, textoSalida, numeroNoches);
        }

        return """
                === Reserva con ID: %d ===
                Noches: %d
                Entrada: %s
                Salida: %s
                Huéspedes: %d
                Precio por noche: %s · Precio total: %s""".formatted(
                id,
                numeroNoches,
                textoEntrada,
                textoSalida,
                numeroHuespedes,
                escribirPrecioEnEuros(precioPorNoche),
                escribirPrecioEnEuros(precioTotal)
        );
    }
}