package Clases;

import java.time.LocalDate;

public class Propietario {
    // ==================== ATRIBUTOS ====================

    private int id;
    private String nombre;
    private String email;
    private String clave;
    private String telefono;
    private Vivienda vivienda;

    // ==================== CONSTRUCTORES ====================

    public Propietario(int id, String nombre, String email, String clave, String telefono) {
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

    public Vivienda getVivienda() {
        return vivienda;
    }

    public void setVivienda(Vivienda vivienda) {
        this.vivienda = vivienda;
    }

    // ==================== OTROS MÉTODOS ====================

    public boolean registrarVivienda(int idVivienda, String nombreVivienda, String ciudad,
                                     String direccion, int maximoHuespedes, double precioPorNoche) {
        if (this.vivienda != null || idVivienda <= 0 || maximoHuespedes <= 0 || precioPorNoche < 0) {
            return false;
        }
        if (nombreVivienda == null || nombreVivienda.equals("")
                || ciudad == null || ciudad.equals("")
                || direccion == null || direccion.equals("")) {
            return false;
        }
        this.vivienda = new Vivienda(idVivienda, nombreVivienda.trim(), ciudad.trim(),
                direccion.trim(), maximoHuespedes, precioPorNoche);
        return true;
    }

    public boolean cambiarDatosVivienda(String nuevoNombre, String nuevaCiudad, String nuevaDireccion,
                                        int nuevoMaximoHuespedes, double nuevoPrecioPorNoche) {
        if (this.vivienda == null) {
            return false;
        }
        if (nuevoNombre == null || nuevoNombre.equals("")
                || nuevaCiudad == null || nuevaCiudad.equals("")
                || nuevaDireccion == null || nuevaDireccion.equals("")
                || nuevoMaximoHuespedes <= 0 || nuevoPrecioPorNoche < 0) {
            return false;
        }
        this.vivienda.setNombre(nuevoNombre);
        this.vivienda.setCiudad(nuevaCiudad);
        this.vivienda.setDireccion(nuevaDireccion);
        this.vivienda.setMaximoHuespedes(nuevoMaximoHuespedes);
        this.vivienda.setPrecioPorNoche(nuevoPrecioPorNoche);
        return true;
    }

    public boolean bloquearFechasNoDisponibles(int idBloqueo, LocalDate fechaInicio, LocalDate fechaFin) {
        if (this.vivienda == null || idBloqueo <= 0 || fechaInicio == null
                || fechaFin == null || !fechaFin.isAfter(fechaInicio)) {
            return false;
        }
        if (!this.vivienda.estaDisponibleEnFechas(fechaInicio, fechaFin)) {
            return false;
        }
        Reserva bloqueo = new Reserva(idBloqueo, fechaInicio, fechaFin, 0, 0.0, true);
        return this.vivienda.guardarReserva(bloqueo);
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
                === Propietario con ID: %d ===
                Perfil: Propietario
                Nombre: %s
                Email: %s
                Teléfono: %s""".formatted(id, nombre, email, telefono);
    }
}
