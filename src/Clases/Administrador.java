package Clases;

public class Administrador {
    // ==================== ATRIBUTOS ====================

    private int id;
    private String nombre;
    private String email;
    private String clave;
    private String telefono;

    // ==================== CONSTRUCTORES ====================

    public Administrador(int id, String nombre, String email, String clave, String telefono) {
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

    // ==================== OTROS MÉTODOS ====================

    public boolean borrarReservaEnUsuariosYViviendas(Reserva reserva, Usuario usuario1, Usuario usuario2,
                                                     Vivienda vivienda1, Vivienda vivienda2) {
        if (reserva == null) {
            return false;
        }
        boolean borradaEnUsuario = false;
        if (usuario1 != null && usuario1.cancelarReserva(reserva.getId())) {
            borradaEnUsuario = true;
        }
        if (usuario2 != null && usuario2.cancelarReserva(reserva.getId())) {
            borradaEnUsuario = true;
        }

        boolean borradaEnVivienda = false;
        if (vivienda1 != null && vivienda1.borrarReserva(reserva)) {
            borradaEnVivienda = true;
        }
        if (vivienda2 != null && vivienda2.borrarReserva(reserva)) {
            borradaEnVivienda = true;
        }

        return borradaEnUsuario || borradaEnVivienda;
    }

    public boolean cancelarReservaPorId(int idReserva, Usuario usuario1, Usuario usuario2,
                                        Propietario propietario1, Propietario propietario2) {
        Vivienda vivienda1 = (propietario1 != null) ? propietario1.getVivienda() : null;
        Vivienda vivienda2 = (propietario2 != null) ? propietario2.getVivienda() : null;

        Reserva reservaEncontrada = null;
        if (vivienda1 != null) {
            reservaEncontrada = vivienda1.buscarReservaPorId(idReserva);
        }
        if (reservaEncontrada == null && vivienda2 != null) {
            reservaEncontrada = vivienda2.buscarReservaPorId(idReserva);
        }
        if (reservaEncontrada == null || reservaEncontrada.isEsBloqueoNoDisponible()) {
            return false;
        }
        return borrarReservaEnUsuariosYViviendas(reservaEncontrada, usuario1, usuario2, vivienda1, vivienda2);
    }

    public String obtenerTextoTodasViviendas(Propietario propietario1, Propietario propietario2) {
        String texto = "";
        if (propietario1 != null && propietario1.getVivienda() != null) {
            texto += propietario1.getVivienda() + "\n";
        }
        if (propietario2 != null && propietario2.getVivienda() != null) {
            texto += propietario2.getVivienda() + "\n";
        }
        return texto.trim();
    }

    public String obtenerTextoTodosUsuarios(Usuario usuario1, Usuario usuario2,
                                            Propietario propietario1, Propietario propietario2) {
        String texto = "";
        if (usuario1 != null) {
            texto += usuario1 + "\n";
        }
        if (usuario2 != null) {
            texto += usuario2 + "\n";
        }
        if (propietario1 != null) {
            texto += propietario1 + "\n";
        }
        if (propietario2 != null) {
            texto += propietario2 + "\n";
        }
        texto += this.toString();
        return texto.trim();
    }

    public String obtenerTextoTodasReservas(Propietario propietario1, Propietario propietario2) {
        String texto = "";
        Vivienda vivienda1 = (propietario1 != null) ? propietario1.getVivienda() : null;
        Vivienda vivienda2 = (propietario2 != null) ? propietario2.getVivienda() : null;

        if (vivienda1 != null && !vivienda1.obtenerTextoReservas().isEmpty()) {
            texto += vivienda1.obtenerTextoReservas() + "\n";
        }
        if (vivienda2 != null && !vivienda2.obtenerTextoReservas().isEmpty()) {
            texto += vivienda2.obtenerTextoReservas() + "\n";
        }
        return texto.trim();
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
                === Administrador con ID: %d ===
                Perfil: Administrador
                Nombre: %s
                Email: %s
                Teléfono: %s""".formatted(id, nombre, email, telefono);
    }
}
