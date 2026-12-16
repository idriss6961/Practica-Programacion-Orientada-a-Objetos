import Clases.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

void main() {
    final String EMAIL_ADMINISTRADOR = "admin";
    final String CLAVE_ADMINISTRADOR = "1234";

    DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    //Establecer usario y propietarios a null
    Usuario usuario1 = null;
    Usuario usuario2 = null;
    Propietario propietario1 = null;
    Propietario propietario2 = null;
    Administrador administrador = new Administrador(1, "Administrador", EMAIL_ADMINISTRADOR, CLAVE_ADMINISTRADOR, "600000000");

    int siguienteIdPersona = 10;
    int siguienteIdVivienda = 100;
    int siguienteIdReserva = 1000;

    String cargarDatosPrueba = IO.readln(
            "¿Quiere que generemos datos de prueba para probar el programa? (s/n): "
    ).trim();

    if (cargarDatosPrueba.equalsIgnoreCase("s")) {
        usuario1 = new Usuario(++siguienteIdPersona, "Idriss ", "idriss", "1234", "600111222");
        usuario2 = new Usuario(++siguienteIdPersona, "Carlos ", "carlos", "1234", "600222333");

        propietario1 = new Propietario(++siguienteIdPersona, "Javier", "javier", "1234", "600333444");
        propietario1.registrarVivienda(++siguienteIdVivienda, "Piso en Granada", "Granada",
                "Calle Pedro Antonio 12", 6, 45.0);

        propietario2 = new Propietario(++siguienteIdPersona, "Daniel ", "daniel", "1234", "600444555");
        propietario2.registrarVivienda(++siguienteIdVivienda, "Apartamento Playa", "Málaga",
                "Paseo Marítimo 8", 4, 70.0);

        usuario1.hacerReserva(++siguienteIdReserva, propietario1.getVivienda(),
                LocalDate.of(2026, 7, 10), LocalDate.of(2026, 7, 15), 2);

        IO.println("""
                
                Datos de prueba creados:
                - Usuario 1: idriss / 1234
                - Usuario 2: carlos / 1234
                - Propietario 1: javier / 1234 (Vivienda en Granada)
                - Propietario 2: daniel / 1234 (Vivienda en Málaga)
                - Administrador: admin / 1234""");
    }

    String opcionMenuPrincipal;
    do {
        opcionMenuPrincipal = IO.readln("""
                
                === ALQUILER VACACIONAL ===
                1.- Entrar como Usuario
                2.- Entrar como Propietario
                3.- Entrar como Administrador
                0.- Salir
                Elija una opción: """).trim();

        switch (opcionMenuPrincipal) {
            case "1" -> {
                Usuario usuarioConectado = null;

                if (usuario1 == null || usuario2 == null) {
                    String quiereRegistrarse = IO.readln(
                            "¿Quiere crear una cuenta nueva de usuario? (s/n): "
                    ).trim();

                    if (quiereRegistrarse.equalsIgnoreCase("s")) {
                        String nombre = IO.readln("Nombre: ").trim();
                        String email = IO.readln("Email: ").trim();
                        String clave = IO.readln("Contraseña: ").trim();
                        String telefono = IO.readln("Teléfono: ").trim();

                        if (!nombre.isEmpty() && !email.isEmpty() && !clave.isEmpty() && !telefono.isEmpty()) {
                            usuarioConectado = new Usuario(++siguienteIdPersona, nombre, email, clave, telefono);
                            if (usuario1 == null) {
                                usuario1 = usuarioConectado;
                            } else {
                                usuario2 = usuarioConectado;
                            }
                            IO.println("Usuario registrado correctamente.");
                        } else {
                            IO.println("Datos incompletos.");
                        }
                    }
                }

                if (usuarioConectado == null) {
                    String email = IO.readln("Email: ").trim();
                    String clave = IO.readln("Contraseña: ").trim();

                    if (usuario1 != null && usuario1.getEmail().equalsIgnoreCase(email) && usuario1.getClave().equals(clave)) {
                        usuarioConectado = usuario1;
                    }
                    if (usuario2 != null && usuario2.getEmail().equalsIgnoreCase(email) && usuario2.getClave().equals(clave)) {
                        usuarioConectado = usuario2;
                    }
                }

                if (usuarioConectado == null) {
                    IO.println("No se pudo iniciar sesión.");
                } else {
                    String opcionUsuario;
                    do {
                        opcionUsuario = IO.readln("""
                                
                                --- Menú Usuario (%s) ---
                                1.- Buscar alojamientos y reservar
                                2.- Ver mis reservas
                                3.- Modificar una reserva
                                4.- Cancelar una reserva
                                5.- Ver mis datos
                                6.- Cambiar mis datos
                                0.- Volver
                                Elija una opción: """.formatted(usuarioConectado.getNombre())).trim();

                        switch (opcionUsuario) {
                            case "1" -> {
                                String ciudad = IO.readln("Ciudad: ").trim();
                                LocalDate fechaEntrada = LocalDate.parse(
                                        IO.readln("Fecha de entrada (dd/MM/yyyy): ").trim(),
                                        formatoFecha
                                );
                                LocalDate fechaSalida = LocalDate.parse(
                                        IO.readln("Fecha de salida (dd/MM/yyyy): ").trim(),
                                        formatoFecha
                                );
                                int numeroHuespedes = Integer.parseInt(
                                        IO.readln("Número de huéspedes: ").trim()
                                );

                                Vivienda vivienda1 = null;
                                if (propietario1 != null) {
                                    vivienda1 = propietario1.getVivienda();
                                }

                                Vivienda vivienda2 = null;
                                if (propietario2 != null) {
                                    vivienda2 = propietario2.getVivienda();
                                }

                                String textoAlojamientos = usuarioConectado.buscarAlojamientosDisponibles(
                                        ciudad, fechaEntrada, fechaSalida, numeroHuespedes, vivienda1, vivienda2
                                );
                                IO.println(textoAlojamientos);

                                String quiereReservar = IO.readln("¿Quiere reservar alguno? (s/n): ").trim();
                                if (quiereReservar.equalsIgnoreCase("s")) {
                                    int idViviendaElegida = Integer.parseInt(
                                            IO.readln("Escriba el ID de la vivienda: ").trim()
                                    );

                                    Vivienda viviendaElegida = null;
                                    if (vivienda1 != null && vivienda1.getId() == idViviendaElegida) {
                                        viviendaElegida = vivienda1;
                                    } else if (vivienda2 != null && vivienda2.getId() == idViviendaElegida) {
                                        viviendaElegida = vivienda2;
                                    }

                                    Reserva reservaCreada = usuarioConectado.hacerReserva(
                                            ++siguienteIdReserva, viviendaElegida, fechaEntrada, fechaSalida, numeroHuespedes
                                    );
                                    if (reservaCreada != null) {
                                        IO.println("Reserva realizada:\n" + reservaCreada);
                                    } else {
                                        IO.println("No se pudo realizar la reserva.");
                                    }
                                }
                            }
                            case "2" -> {
                                String textoReservas = usuarioConectado.obtenerTextoReservas();
                                if (textoReservas.isEmpty()) {
                                    IO.println("No tienes reservas.");
                                } else {
                                    IO.println(textoReservas);
                                }
                            }
                            case "3" -> {
                                int idReserva = Integer.parseInt(
                                        IO.readln("ID de la reserva a cambiar: ").trim()
                                );
                                LocalDate nuevaEntrada = LocalDate.parse(
                                        IO.readln("Nueva fecha de entrada (dd/MM/yyyy): ").trim(),
                                        formatoFecha
                                );
                                LocalDate nuevaSalida = LocalDate.parse(
                                        IO.readln("Nueva fecha de salida (dd/MM/yyyy): ").trim(),
                                        formatoFecha
                                );
                                int nuevosHuespedes = Integer.parseInt(
                                        IO.readln("Nuevo número de huéspedes: ").trim()
                                );

                                boolean modificada = usuarioConectado.cambiarReserva(
                                        idReserva, nuevaEntrada, nuevaSalida, nuevosHuespedes
                                );
                                if (modificada) {
                                    IO.println("Reserva cambiada correctamente.");
                                } else {
                                    IO.println("No se pudo cambiar la reserva.");
                                }
                            }
                            case "4" -> {
                                int idReserva = Integer.parseInt(
                                        IO.readln("ID de la reserva a cancelar: ").trim()
                                );
                                Reserva reservaEncontrada = usuarioConectado.buscarReservaPorId(idReserva);
                                boolean cancelada = usuarioConectado.cancelarReserva(idReserva);

                                if (cancelada && reservaEncontrada != null) {
                                    if (propietario1 != null && propietario1.getVivienda() != null) {
                                        propietario1.getVivienda().borrarReserva(reservaEncontrada);
                                    }
                                    if (propietario2 != null && propietario2.getVivienda() != null) {
                                        propietario2.getVivienda().borrarReserva(reservaEncontrada);
                                    }
                                }

                                if (cancelada) {
                                    IO.println("Reserva cancelada.");
                                } else {
                                    IO.println("No se encontró esa reserva.");
                                }
                            }
                            case "5" -> IO.println(usuarioConectado.toString());
                            case "6" -> {
                                String nuevoNombre = IO.readln("Nuevo nombre: ").trim();
                                String nuevoEmail = IO.readln("Nuevo email: ").trim();
                                String nuevaClave = IO.readln("Nueva contraseña: ").trim();
                                String nuevoTelefono = IO.readln("Nuevo teléfono: ").trim();

                                boolean actualizado = usuarioConectado.cambiarDatosPerfil(
                                        nuevoNombre, nuevoEmail, nuevaClave, nuevoTelefono
                                );
                                if (actualizado) {
                                    IO.println("Datos actualizados.");
                                } else {
                                    IO.println("No se pudieron actualizar los datos.");
                                }
                            }
                            case "0" -> IO.println("Volviendo al menú principal...");
                            default -> IO.println("Opción no válida.");
                        }
                    } while (!opcionUsuario.equals("0"));
                }
            }

            case "2" -> {
                Propietario propietarioConectado = null;

                if (propietario1 == null || propietario2 == null) {
                    String quiereRegistrarse = IO.readln(
                            "¿Quiere crear una cuenta nueva de propietario? (s/n): "
                    ).trim();

                    if (quiereRegistrarse.equalsIgnoreCase("s")) {
                        String nombre = IO.readln("Nombre: ").trim();
                        String email = IO.readln("Email: ").trim();
                        String clave = IO.readln("Contraseña: ").trim();
                        String telefono = IO.readln("Teléfono: ").trim();

                        if (!nombre.isEmpty() && !email.isEmpty() && !clave.isEmpty() && !telefono.isEmpty()) {
                            propietarioConectado = new Propietario(++siguienteIdPersona, nombre, email, clave, telefono);
                            if (propietario1 == null) {
                                propietario1 = propietarioConectado;
                            } else {
                                propietario2 = propietarioConectado;
                            }
                            IO.println("Propietario registrado correctamente.");
                        } else {
                            IO.println("Datos incompletos.");
                        }
                    }
                }

                if (propietarioConectado == null) {
                    String email = IO.readln("Email: ").trim();
                    String clave = IO.readln("Contraseña: ").trim();

                    if (propietario1 != null && propietario1.getEmail().equalsIgnoreCase(email) && propietario1.getClave().equals(clave)) {
                        propietarioConectado = propietario1;
                    }
                    if (propietario2 != null && propietario2.getEmail().equalsIgnoreCase(email) && propietario2.getClave().equals(clave)) {
                        propietarioConectado = propietario2;
                    }
                }

                if (propietarioConectado == null) {
                    IO.println("No se pudo iniciar sesión.");
                } else {
                    String opcionPropietario;
                    do {
                        opcionPropietario = IO.readln("""
                                
                                --- Menú Propietario (%s) ---
                                1.- Registrar o ver mi vivienda
                                2.- Cambiar datos de mi vivienda
                                3.- Ver reservas de mi vivienda
                                4.- Bloquear fechas como no disponibles
                                5.- Ver mis datos
                                6.- Cambiar mis datos
                                0.- Volver
                                Elija una opción: """.formatted(propietarioConectado.getNombre())).trim();

                        switch (opcionPropietario) {
                            case "1" -> {
                                if (propietarioConectado.getVivienda() != null) {
                                    IO.println(propietarioConectado.getVivienda().toString());
                                } else {
                                    String nombreVivienda = IO.readln("Nombre de la vivienda: ").trim();
                                    String ciudad = IO.readln("Ciudad: ").trim();
                                    String direccion = IO.readln("Dirección: ").trim();
                                    int maximoHuespedes = Integer.parseInt(
                                            IO.readln("Máximo de huéspedes: ").trim()
                                    );
                                    double precioPorNoche = Double.parseDouble(
                                            IO.readln("Precio por noche: ").trim()
                                    );

                                    boolean registrada = propietarioConectado.registrarVivienda(
                                            ++siguienteIdVivienda, nombreVivienda, ciudad, direccion, maximoHuespedes, precioPorNoche
                                    );
                                    if (registrada) {
                                        IO.println("Vivienda registrada:\n" + propietarioConectado.getVivienda());
                                    } else {
                                        IO.println("No se pudo registrar la vivienda.");
                                    }
                                }
                            }
                            case "2" -> {
                                String nuevoNombre = IO.readln("Nuevo nombre: ").trim();
                                String nuevaCiudad = IO.readln("Nueva ciudad: ").trim();
                                String nuevaDireccion = IO.readln("Nueva dirección: ").trim();
                                int nuevoMaximoHuespedes = Integer.parseInt(
                                        IO.readln("Nuevo máximo de huéspedes: ").trim()
                                );
                                double nuevoPrecioPorNoche = Double.parseDouble(
                                        IO.readln("Nuevo precio por noche: ").trim()
                                );

                                boolean actualizada = propietarioConectado.cambiarDatosVivienda(
                                        nuevoNombre, nuevaCiudad, nuevaDireccion, nuevoMaximoHuespedes, nuevoPrecioPorNoche
                                );
                                if (actualizada) {
                                    IO.println("Vivienda actualizada.");
                                } else {
                                    IO.println("No se pudo actualizar la vivienda.");
                                }
                            }
                            case "3" -> {
                                if (propietarioConectado.getVivienda() == null) {
                                    IO.println("Aún no tienes ninguna vivienda.");
                                } else {
                                    String textoReservas = propietarioConectado.getVivienda().obtenerTextoReservas();
                                    if (textoReservas.isEmpty()) {
                                        IO.println("Tu vivienda no tiene reservas.");
                                    } else {
                                        IO.println(textoReservas);
                                    }
                                }
                            }
                            case "4" -> {
                                LocalDate fechaInicio = LocalDate.parse(
                                        IO.readln("Fecha de inicio (dd/MM/yyyy): ").trim(),
                                        formatoFecha
                                );
                                LocalDate fechaFin = LocalDate.parse(
                                        IO.readln("Fecha de fin (dd/MM/yyyy): ").trim(),
                                        formatoFecha
                                );
                                boolean bloqueado = propietarioConectado.bloquearFechasNoDisponibles(
                                        ++siguienteIdReserva, fechaInicio, fechaFin
                                );
                                if (bloqueado) {
                                    IO.println("Fechas bloqueadas correctamente.");
                                } else {
                                    IO.println("No se pudieron bloquear esas fechas.");
                                }
                            }
                            case "5" -> IO.println(propietarioConectado.toString());
                            case "6" -> {
                                String nuevoNombre = IO.readln("Nuevo nombre: ").trim();
                                String nuevoEmail = IO.readln("Nuevo email: ").trim();
                                String nuevaClave = IO.readln("Nueva contraseña: ").trim();
                                String nuevoTelefono = IO.readln("Nuevo teléfono: ").trim();

                                boolean actualizado = propietarioConectado.cambiarDatosPerfil(
                                        nuevoNombre, nuevoEmail, nuevaClave, nuevoTelefono
                                );
                                if (actualizado) {
                                    IO.println("Datos actualizados.");
                                } else {
                                    IO.println("No se pudieron actualizar los datos.");
                                }
                            }
                            case "0" -> IO.println("Volviendo al menú principal...");
                            default -> IO.println("Opción no válida.");
                        }
                    } while (!opcionPropietario.equals("0"));
                }
            }

            case "3" -> {
                String email = IO.readln("Email del administrador: ").trim();
                String clave = IO.readln("Contraseña del administrador: ").trim();

                if (email.equals(EMAIL_ADMINISTRADOR) && clave.equals(CLAVE_ADMINISTRADOR)) {
                    String opcionAdmin;
                    do {
                        opcionAdmin = IO.readln("""
                                
                                --- Menú Administrador ---
                                1.- Ver todas las viviendas
                                2.- Ver todos los usuarios
                                3.- Ver todas las reservas
                                4.- Cancelar reserva por ID
                                5.- Ver mis datos
                                6.- Cambiar mis datos
                                0.- Volver
                                Elija una opción: """).trim();

                        switch (opcionAdmin) {
                            case "1" -> {
                                String textoViviendas = administrador.obtenerTextoTodasViviendas(propietario1, propietario2);
                                if (textoViviendas.isEmpty()) {
                                    IO.println("No hay viviendas registradas.");
                                } else {
                                    IO.println(textoViviendas);
                                }
                            }
                            case "2" -> IO.println(
                                    administrador.obtenerTextoTodosUsuarios(usuario1, usuario2, propietario1, propietario2)
                            );
                            case "3" -> {
                                String textoReservas = administrador.obtenerTextoTodasReservas(propietario1, propietario2);
                                if (textoReservas.isEmpty()) {
                                    IO.println("No hay reservas registradas.");
                                } else {
                                    IO.println(textoReservas);
                                }
                            }
                            case "4" -> {
                                int idReserva = Integer.parseInt(
                                        IO.readln("ID de la reserva a cancelar: ").trim()
                                );
                                boolean cancelada = administrador.cancelarReservaPorId(
                                        idReserva, usuario1, usuario2, propietario1, propietario2
                                );
                                if (cancelada) {
                                    IO.println("Reserva cancelada.");
                                } else {
                                    IO.println("No se encontró esa reserva.");
                                }
                            }
                            case "5" -> IO.println(administrador.toString());
                            case "6" -> {
                                String nuevoNombre = IO.readln("Nuevo nombre: ").trim();
                                String nuevoEmail = IO.readln("Nuevo email: ").trim();
                                String nuevaClave = IO.readln("Nueva contraseña: ").trim();
                                String nuevoTelefono = IO.readln("Nuevo teléfono: ").trim();

                                boolean actualizado = administrador.cambiarDatosPerfil(
                                        nuevoNombre, nuevoEmail, nuevaClave, nuevoTelefono
                                );
                                if (actualizado) {
                                    IO.println("Datos actualizados.");
                                } else {
                                    IO.println("No se pudieron actualizar los datos.");
                                }
                            }
                            case "0" -> IO.println("Volviendo al menú principal...");
                            default -> IO.println("Opción no válida.");
                        }
                    } while (!opcionAdmin.equals("0"));
                } else {
                    IO.println("Credenciales de administrador incorrectas.");
                }
            }

            case "0" -> IO.println("Hasta pronto.");
            default -> IO.println("Opción no válida.");
        }
    } while (!opcionMenuPrincipal.equals("0"));
}
