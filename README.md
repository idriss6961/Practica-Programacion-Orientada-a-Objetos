Plataforma de Alquiler Vacacional (UD03)

Aplicación de consola desarrollada en Java para gestionar una plataforma de alquiler de alojamientos vacacionales con tres perfiles diferenciados: Usuario, Propietario y Administrador.

Requisitos del sistema

Java JDK 25 o superior instalado. En caso de no tenerlo, puedes descargarlo desde la web oficial de Oracle: Descargar Java JDK.

IntelliJ IDEA instalado (opcional, para ver o editar el código). Puedes descargarlo aquí: Descargar IntelliJ IDEA.

Una vez tengas el entorno listo, existen dos opciones para ejecutar el proyecto:

Desde el IDE: Abrir IntelliJ IDEA tras descargar los archivos y cargar el proyecto para inspeccionar todas las clases y archivos .java.

Ejecución directa: Abrir el archivo .jar o ejecutar el archivo .bat incluidos en la carpeta del proyecto para ver el programa en funcionamiento directamente en consola.

Límites y reglas de funcionamiento

El sistema establece las siguientes restricciones como base de funcionamiento:
Usuarios                                    Máximo 2 usuarios registrados simultáneamente
Reservas por usuario                        Máximo 2 reservas activas por cada usuario
Propietarios                                Máximo 2 propietarios registrados simultáneamente
Viviendas por propietario                   Máximo 1 vivienda por cada propietario
Reservas/bloqueos por vivienda              Máximo 2 periodos ocupados por vivienda
Administrador                               Cuenta única del sistema (admin / 1234)



Datos de prueba creados:
Usuario 1: idriss / 1234
Usuario 2: carlos / 1234
Propietario 1: javier / 1234 (Vivienda en Granada)
Propietario 2: daniel / 1234 (Vivienda en Málaga)
Administrador: admin / 1234

2. Menú Principal

Tras el arranque se muestra el menú principal con las opciones de acceso según el perfil:

1.- Entrar como Usuario
2.- Entrar como Propietario
3.- Entrar como Administrador
0.- Salir (finaliza la ejecución del programa).

=== ALQUILER VACACIONAL ===
1.- Entrar como Usuario
2.- Entrar como Propietario
3.- Entrar como Administrador
0.- Salir
Elija una opción:

3. Perfil Usuario
Al elegir la opción 1 en el menú principal:
Si quedan huecos libres (menos de 2 usuarios), el programa pregunta si deseas crear una cuenta nueva pidiendo nombre, email, contraseña y teléfono.
En caso contrario (o si respondes n), solicita email y contraseña para iniciar sesión.

=== ALQUILER VACACIONAL ===
1.- Entrar como Usuario
2.- Entrar como Propietario
3.- Entrar como Administrador
0.- Salir
Elija una opción:1
¿Quiere crear una cuenta nueva de usuario? (s/n): s
Nombre: Idriss
Email: ejemplo@gmail.com
Contraseña: 1234
Teléfono: 600600600
Usuario registrado correctamente.


Una vez dentro, el Menú Usuario ofrece las siguientes opciones:
Opción 1: Buscar alojamientos y reservar
Solicita ciudad, fecha de entrada (dd/MM/yyyy), fecha de salida (dd/MM/yyyy) y número de huéspedes. Clasifica los alojamientos de esa ciudad en tres bloques (mostrando únicamente los que tengan resultados):

Alojamientos con disponibilidad: caben los huéspedes y están libres en esas fechas.
Alojamientos sin disponibilidad en esas fechas: caben los huéspedes, pero ya tienen una reserva o un bloqueo que se solapa.
Alojamientos para menos huéspedes de los que buscas: su capacidad máxima es inferior al grupo indicado.
A continuación pregunta si deseas reservar alguno (s/n). Si respondes s, pide el ID de la vivienda y crea la reserva vinculándola tanto al usuario como a la vivienda (siempre que ninguno haya superado su límite de 2 reservas).

Menú Usuario (idriss)
1.- Buscar alojamientos y reservar
2.- Ver mis reservas
3.- Modificar una reserva
4.- Cancelar una reserva
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:1
Ciudad: granada
Fecha de entrada (dd/MM/yyyy): 02/12/2026
Fecha de salida (dd/MM/yyyy): 06/12/2026
Número de huéspedes: 3
No hay alojamientos en granada.
¿Quiere reservar alguno? (s/n): n


Opción 2: Ver mis reservas

Muestra en pantalla el detalle de las reservas activas del usuario conectado (ID, noches, fechas, huéspedes, precio por noche y precio total) o avisa si no tiene ninguna.

Menú Usuario (Idriss)
1.- Buscar alojamientos y reservar
2.- Ver mis reservas
3.- Modificar una reserva
4.- Cancelar una reserva
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:2
=== Reserva con ID: 1001 ===
Noches: 5
Entrada: 10/07/2026
Salida: 15/07/2026
Huéspedes: 2
Precio por noche: 45 € Precio total: 225 €


Opción 3: Modificar una reserva

Pide el ID de la reserva a modificar junto con la nueva fecha de entrada, nueva fecha de salida y nuevo número de huéspedes, recalculando automáticamente las noches y el precio total.

Menú Usuario (Idriss)
1.- Buscar alojamientos y reservar
2.- Ver mis reservas
3.- Modificar una reserva
4.- Cancelar una reserva
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción: 3
ID de la reserva a cambiar: 1001
Nueva fecha de entrada (dd/MM/yyyy): 08/12/2026
Nueva fecha de salida (dd/MM/yyyy): 12/12/2026
Nuevo número de huéspedes: 2
Reserva cambiada correctamente.


Opción 4: Cancelar una reserva

Solicita el ID de la reserva a cancelar. Al confirmarse, elimina la referencia de la reserva tanto en el perfil del usuario como en la vivienda correspondiente para liberar esas fechas.
Menú Usuario (Idriss)
1.- Buscar alojamientos y reservar
2.- Ver mis reservas
3.- Modificar una reserva
4.- Cancelar una reserva
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción: 4
ID de la reserva a cancelar: 1001
Reserva cancelada.


Opción 5: Ver mis datos

Muestra la ficha con los datos personales del usuario conectado (ID, perfil, nombre, email y teléfono).

Menú Usuario (Idriss)
1.- Buscar alojamientos y reservar
2.- Ver mis reservas
3.- Modificar una reserva
4.- Cancelar una reserva
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:5
=== Usuario con ID: 11 ===
Perfil: Usuario
Nombre: Idriss
Email: idriss
Teléfono: 600111222


Opción 6: Cambiar mis datos

Permite actualizar el nombre, email, contraseña y teléfono del usuario conectado.

Menú Usuario (Idriss)
1.- Buscar alojamientos y reservar
2.- Ver mis reservas
3.- Modificar una reserva
4.- Cancelar una reserva
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción: 6
Nuevo nombre: Idriss
Nuevo email: ejemplo@gmail.com
Nueva contraseña: 1234
Nuevo teléfono: 600222111
Datos actualizados.

Menú Usuario (Idriss)
1.- Buscar alojamientos y reservar
2.- Ver mis reservas
3.- Modificar una reserva
4.- Cancelar una reserva
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:5
=== Usuario con ID: 11 ===
Perfil: Usuario
Nombre: Idriss
Email: ejemplo@gmail.com
Teléfono: 600222111


Opción 0: Volver

Cierra la sesión del usuario y regresa al menú principal.

Menú Usuario (Idriss)
1.- Buscar alojamientos y reservar
2.- Ver mis reservas
3.- Modificar una reserva
4.- Cancelar una reserva
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:0
Volviendo al menú principal...


4. Perfil Propietario

Al elegir la opción 2 en el menú principal:

Si hay menos de 2 propietarios registrados, permite crear una cuenta nueva de propietario (nombre, email, contraseña y teléfono).

Si no se registra uno nuevo, solicita email y contraseña para iniciar sesión.

=== ALQUILER VACACIONAL ===
1.- Entrar como Usuario
2.- Entrar como Propietario
3.- Entrar como Administrador
0.- Salir
Elija una opción:2
Email: daniel
Contraseña: 1234


Dentro del Menú Propietario se dispone de las siguientes opciones:

Menú Propietario (Daniel )
1.- Registrar o ver mi vivienda
2.- Cambiar datos de mi vivienda
3.- Ver reservas de mi vivienda
4.- Bloquear fechas como no disponibles
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:


Opción 1: Registrar o ver mi vivienda

Si el propietario aún no tiene vivienda, pide nombre de la vivienda, ciudad, dirección, máximo de huéspedes y precio por noche para darla de alta.

Si ya tiene una vivienda registrada, muestra todos sus datos por pantalla (respetando el límite de 1 vivienda por propietario).

Menú Propietario (Daniel)
1.- Registrar o ver mi vivienda
2.- Cambiar datos de mi vivienda
3.- Ver reservas de mi vivienda
4.- Bloquear fechas como no disponibles
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:1
=== Alojamiento con ID: 102 ===
Vivienda: Apartamento Playa
Ciudad: Málaga
Dirección: Paseo Marítimo 8
Número de huéspedes máximo: 4
Precio por noche: 70 €


Opción 2: Cambiar datos de mi vivienda

Permite editar el nombre, ciudad, dirección, máximo de huéspedes y precio por noche de la vivienda del propietario.

Menú Propietario (Daniel )
1.- Registrar o ver mi vivienda
2.- Cambiar datos de mi vivienda
3.- Ver reservas de mi vivienda
4.- Bloquear fechas como no disponibles
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:2
Nuevo nombre: Daniel
Nueva ciudad: Sevilla
Nueva dirección: Calle Sierpes
Nuevo máximo de huéspedes: 6
Nuevo precio por noche: 40
Vivienda actualizada


Opción 3: Ver reservas de mi vivienda

Lista todas las reservas realizadas por usuarios sobre la vivienda del propietario (sin incluir los bloqueos internos de mantenimiento).

Menú Propietario (Daniel )
1.- Registrar o ver mi vivienda
2.- Cambiar datos de mi vivienda
3.- Ver reservas de mi vivienda
4.- Bloquear fechas como no disponibles
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción: 3
Tu vivienda no tiene reservas.


Opción 4: Bloquear fechas como no disponibles

Permite al propietario marcar un rango de fechas (fecha de inicio y fecha de fin en formato dd/MM/yyyy) como no disponible (por ejemplo, por obras o uso personal), siempre que esas fechas estén libres y quede hueco en la vivienda.

Menú Propietario (Daniel)
1.- Registrar o ver mi vivienda
2.- Cambiar datos de mi vivienda
3.- Ver reservas de mi vivienda
4.- Bloquear fechas como no disponibles
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción: 4
Fecha de inicio (dd/MM/yyyy): 08/12/2026
Fecha de fin (dd/MM/yyyy): 30/12/2026
Fechas bloqueadas correctamente.


Opción 5: Ver mis datos

Muestra la ficha personal del propietario conectado (ID, perfil, nombre, email y teléfono).

Menú Propietario (Daniel)
1.- Registrar o ver mi vivienda
2.- Cambiar datos de mi vivienda
3.- Ver reservas de mi vivienda
4.- Bloquear fechas como no disponibles
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:5
=== Propietario con ID: 14 ===
Perfil: Propietario
Nombre: Daniel
Email: daniel
Teléfono: 600444555


Opción 6: Cambiar mis datos

Permite modificar el nombre, email, contraseña y teléfono del propietario.

Menú Propietario (Daniel)
1.- Registrar o ver mi vivienda
2.- Cambiar datos de mi vivienda
3.- Ver reservas de mi vivienda
4.- Bloquear fechas como no disponibles
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:6
Nuevo nombre: Daniel
Nuevo email: ejemplodaniel@gmail.com
Nueva contraseña: 4321
Nuevo teléfono: 600555444
Datos actualizados.

Menú Propietario (Daniel)
1.- Registrar o ver mi vivienda
2.- Cambiar datos de mi vivienda
3.- Ver reservas de mi vivienda
4.- Bloquear fechas como no disponibles
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:5
=== Propietario con ID: 14 ===
Perfil: Propietario
Nombre: Daniel
Email: ejemplodaniel@gmail.com
Teléfono: 600555444


Opción 0: Volver

Cierra la sesión del propietario y vuelve al menú principal.

5. Perfil Administrador

Al elegir la opción 3 en el menú principal, solicita el email (admin) y la contraseña (1234) del administrador.

=== ALQUILER VACACIONAL ===
1.- Entrar como Usuario
2.- Entrar como Propietario
3.- Entrar como Administrador
0.- Salir
Elija una opción: 3
Email del administrador: admin
Contraseña del administrador: 1234


El Menú Administrador incluye las siguientes opciones:

1.- Ver todas las viviendas

2.- Ver todos los usuarios

3.- Ver todas las reservas

4.- Cancelar reserva por ID

5.- Ver mis datos

6.- Cambiar mis datos

0.- Volver

Opción 1: Ver todas las viviendas

Muestra todas las viviendas dadas de alta por los propietarios del sistema.

Elija una opción:1
=== Alojamiento con ID: 101 ===
Vivienda: Piso en Granada
Ciudad: Granada
Dirección: Calle Pedro Antonio 12
Número de huéspedes máximo: 6
Precio por noche: 45 €
=== Alojamiento con ID: 102 ===
Vivienda: Daniel
Ciudad: Sevilla
Dirección: Calle Sierpes
Número de huéspedes máximo: 6
Precio por noche: 40 €


Opción 2: Ver todos los usuarios

Muestra un listado completo con todos los perfiles registrados en el sistema: usuarios, propietarios y el propio administrador.

Elija una opción:2
=== Usuario con ID: 11 ===
Perfil: Usuario
Nombre: Idriss
Email: ejemplo@gmail.com
Teléfono: 600222111
=== Usuario con ID: 12 ===
Perfil: Usuario
Nombre: Carlos
Email: carlos
Teléfono: 600222333
=== Propietario con ID: 13 ===
Perfil: Propietario
Nombre: Javier
Email: javier
Teléfono: 600333444
=== Propietario con ID: 14 ===
Perfil: Propietario
Nombre: Daniel
Email: ejemplodaniel@gmail.com
Teléfono: 600555444
=== Administrador con ID: 1 ===
Perfil: Administrador
Nombre: Administrador
Email: admin
Teléfono: 600000000


Opción 3: Ver todas las reservas

Muestra todas las reservas activas de usuarios en las viviendas de la plataforma.

Menú Administrador
1.- Ver todas las viviendas
2.- Ver todos los usuarios
3.- Ver todas las reservas
4.- Cancelar reserva por ID
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:3
No hay reservas registradas.


Opción 4: Cancelar reserva por ID

Solicita el ID de una reserva y la cancela eliminando su referencia tanto de la vivienda como del usuario que la realizó (no permite cancelar bloqueos de no disponibilidad del propietario).

Menú Administrador
1.- Ver todas las viviendas
2.- Ver todos los usuarios
3.- Ver todas las reservas
4.- Cancelar reserva por ID
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción: 4
ID de la reserva a cancelar: 1001
No se encontró esa reserva.


Opción 5: Ver mis datos

Muestra los datos personales del administrador.

Menú Administrador
1.- Ver todas las viviendas
2.- Ver todos los usuarios
3.- Ver todas las reservas
4.- Cancelar reserva por ID
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:5
=== Administrador con ID: 1 ===
Perfil: Administrador
Nombre: Administrador
Email: admin
Teléfono: 600000000


Opción 6: Cambiar mis datos

Permite modificar el nombre, email, contraseña y teléfono del administrador en memoria.

Menú Administrador
1.- Ver todas las viviendas
2.- Ver todos los usuarios
3.- Ver todas las reservas
4.- Cancelar reserva por ID
5.- Ver mis datos
6.- Cambiar mis datos
0.- Volver
Elija una opción:6
Nuevo nombre: Administrador
Nuevo email: administrador@gmail.com
Nueva contraseña: 123456
Nuevo teléfono: 600000011
Datos actualizados.


Opción 0: Volver

Cierra la sesión de administración y regresa al menú principal.

Autores

Proyecto desarrollado por Daniel Rufian e Idriss Haouzi.


