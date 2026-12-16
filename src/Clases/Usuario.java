package Clases;

import java.time.LocalDate;

public class Usuario {

    // ==================== ATRIBUTOS ====================

    private int id;
    private String nombre;
    private String email;
    private String clave;
    private String telefono;
    private Reserva reserva1;
    private Reserva reserva2;

    // ==================== CONSTRUCTORES ====================

    public Usuario(int id, String nombre, String email, String clave, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.clave = clave;
        this.telefono = telefono;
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

    public String getEmail() {
        return email;
    }

    public boolean setEmail(String email) {
        if (email == null || email.equals("")) {
            return false;
        }
        this.email = email.trim();
        return true;
    }

    public String getClave() {
        return clave;
    }

    public boolean setClave(String clave) {
        if (clave == null || clave.equals("")) {
            return false;
        }
        this.clave = clave.trim();
        return true;
    }

    public String getTelefono() {
        return telefono;
    }

    public boolean setTelefono(String telefono) {
        if (telefono == null || telefono.equals("")) {
            return false;
        }
        this.telefono = telefono.trim();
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

    public boolean puedeHacerMasReservas() {
        return reserva1 == null || reserva2 == null;
    }

    public Reserva hacerReserva(int idReserva, Vivienda vivienda, LocalDate fechaEntrada,
                                LocalDate fechaSalida, int numeroHuespedes) {
        if (!puedeHacerMasReservas() || vivienda == null || idReserva <= 0) {
            return null;
        }
        if (!vivienda.admiteHuespedes(numeroHuespedes) || !vivienda.estaDisponibleEnFechas(fechaEntrada, fechaSalida)) {
            return null;
        }

        Reserva nuevaReserva = new Reserva(idReserva, fechaEntrada, fechaSalida, numeroHuespedes,
                vivienda.getPrecioPorNoche(), false);
        boolean guardadaEnVivienda = vivienda.guardarReserva(nuevaReserva);
        if (!guardadaEnVivienda) {
            return null;
        }

        if (reserva1 == null) {
            reserva1 = nuevaReserva;
        } else {
            reserva2 = nuevaReserva;
        }
        return nuevaReserva;
    }

    public boolean cambiarReserva(int idReserva, LocalDate nuevaEntrada, LocalDate nuevaSalida, int nuevosHuespedes) {
        Reserva reservaEncontrada = buscarReservaPorId(idReserva);
        if (reservaEncontrada == null) {
            return false;
        }
        return reservaEncontrada.cambiarFechasYHuespedes(nuevaEntrada, nuevaSalida, nuevosHuespedes);
    }

    public boolean cancelarReserva(int idReserva) {
        if (reserva1 != null && reserva1.getId() == idReserva) {
            reserva1 = null;
            return true;
        }
        if (reserva2 != null && reserva2.getId() == idReserva) {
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
        if (reserva1 != null) {
            texto += reserva1 + "\n";
        }
        if (reserva2 != null) {
            texto += reserva2 + "\n";
        }
        return texto.trim();
    }

    public String buscarAlojamientosDisponibles(String ciudad, LocalDate entrada, LocalDate salida,
                                                int numeroHuespedes, Vivienda vivienda1, Vivienda vivienda2) {
        if (ciudad == null || ciudad.equals("") || entrada == null || salida == null
                || !salida.isAfter(entrada) || numeroHuespedes <= 0) {
            return "Datos de búsqueda no válidos (revise ciudad, fechas y número de huéspedes).";
        }

        String ciudadBuscada = ciudad.trim();
        boolean vivienda1EstaEnCiudad = vivienda1 != null && vivienda1.getCiudad().equalsIgnoreCase(ciudadBuscada);
        boolean vivienda2EstaEnCiudad = vivienda2 != null && vivienda2.getCiudad().equalsIgnoreCase(ciudadBuscada);

        if (!vivienda1EstaEnCiudad && !vivienda2EstaEnCiudad) {
            return "No hay alojamientos en " + ciudadBuscada + ".";
        }

        boolean vivienda1TieneCapacidad = vivienda1EstaEnCiudad && vivienda1.admiteHuespedes(numeroHuespedes);
        boolean vivienda2TieneCapacidad = vivienda2EstaEnCiudad && vivienda2.admiteHuespedes(numeroHuespedes);

        boolean vivienda1EstaLibre = vivienda1EstaEnCiudad && vivienda1.estaDisponibleEnFechas(entrada, salida);
        boolean vivienda2EstaLibre = vivienda2EstaEnCiudad && vivienda2.estaDisponibleEnFechas(entrada, salida);

        boolean hayDisponibles = (vivienda1TieneCapacidad && vivienda1EstaLibre) || (vivienda2TieneCapacidad && vivienda2EstaLibre);
        boolean hayOcupadas = (vivienda1TieneCapacidad && !vivienda1EstaLibre) || (vivienda2TieneCapacidad && !vivienda2EstaLibre);
        boolean hayPequenas = (vivienda1EstaEnCiudad && !vivienda1TieneCapacidad) || (vivienda2EstaEnCiudad && !vivienda2EstaLibre);

        String textoResultado = "";

        if (hayDisponibles) {
            textoResultado += "\nHemos encontrado los siguientes alojamientos con disponibilidad:\n";
            if (vivienda1TieneCapacidad && vivienda1EstaLibre) {
                textoResultado += vivienda1 + "\n";
            }
            if (vivienda2TieneCapacidad && vivienda2EstaLibre) {
                textoResultado += vivienda2 + "\n";
            }
        } else {
            textoResultado += "\nNo hay alojamientos con disponibilidad en esas fechas.\n";
        }

        if (hayOcupadas) {
            textoResultado += "\nAlojamientos sin disponibilidad en esas fechas:\n";
            if (vivienda1TieneCapacidad && !vivienda1EstaLibre) {
                textoResultado += vivienda1 + "\n";
            }
            if (vivienda2TieneCapacidad && !vivienda2EstaLibre) {
                textoResultado += vivienda2 + "\n";
            }
        }

        if (hayPequenas) {
            textoResultado += "\nAlojamientos para menos huéspedes de los que buscas:\n";
            if (vivienda1EstaEnCiudad && !vivienda1TieneCapacidad) {
                textoResultado += vivienda1 + "\n";
            }
            if (vivienda2EstaEnCiudad && !vivienda2TieneCapacidad) {
                textoResultado += vivienda2 + "\n";
            }
        }

        return textoResultado.trim();
    }

    public boolean cambiarDatosPerfil(String nuevoNombre, String nuevoEmail, String nuevaClave, String nuevoTelefono) {
        if (nuevoNombre == null || nuevoNombre.equals("") || nuevoEmail == null || nuevoEmail.equals("")
                || nuevaClave == null || nuevaClave.equals("") || nuevoTelefono == null || nuevoTelefono.equals("")) {
            return false;
        }
        setNombre(nuevoNombre);
        setEmail(nuevoEmail);
        setClave(nuevaClave);
        setTelefono(nuevoTelefono);
        return true;
    }

    @Override
    public String toString() {
        return """
                === Usuario con ID: %d ===
                Perfil: Usuario
                Nombre: %s
                Email: %s
                Teléfono: %s""".formatted(id, nombre, email, telefono);
    }
}
