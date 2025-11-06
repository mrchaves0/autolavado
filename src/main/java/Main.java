import dao.clientesDAO;
import dao.clientesDAOImpl;
import dao.vehiculosDAO;
import dao.vehiculosDAOImpl;
import dao.serviciosDAO;
import dao.serviciosDAOImpl;
import dao.registrosLavadoDAO;
import dao.registrosLavadoDAOImpl;
import model.clientes;
import model.vehiculos;
import model.servicios;
import model.registrosLavado;
import util.ConexionBD;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Time;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Connection connection = ConexionBD.obtenerConexion()) {
            if (connection == null) {
                System.out.println("Error de conexion");
                return;
            }

            clientesDAO clienteDAO = new clientesDAOImpl();
            vehiculosDAO vehiculoDAO = new vehiculosDAOImpl();
            serviciosDAO servicioDAO = new serviciosDAOImpl();
            registrosLavadoDAO registroDAO = new registrosLavadoDAOImpl();

            Scanner scanner = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\n1. Clientes");
                System.out.println("2. Vehiculos");
                System.out.println("3. Servicios");
                System.out.println("4. Registros");
                System.out.println("5. Reportes");
                System.out.println("0. Salir");
                System.out.print("Opcion: ");
                opcion = leerNumero(scanner);

                switch (opcion) {
                    case 1:
                        gestionarClientes(scanner, clienteDAO);
                        break;
                    case 2:
                        gestionarVehiculos(scanner, vehiculoDAO);
                        break;
                    case 3:
                        gestionarServicios(scanner, servicioDAO);
                        break;
                    case 4:
                        gestionarRegistros(scanner, registroDAO, vehiculoDAO, servicioDAO);
                        break;
                    case 5:
                        mostrarReportes(scanner, registroDAO, vehiculoDAO);
                        break;
                }
            } while (opcion != 0);

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void gestionarClientes(Scanner scanner, clientesDAO dao) {
        int op;
        do {
            System.out.println("\nClientes:");
            System.out.println("1. Nuevo");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Lista completa");
            System.out.println("4. Editar");
            System.out.println("5. Eliminar");
            System.out.println("0. Atras");
            System.out.print("Opcion: ");
            op = leerNumero(scanner);

            switch (op) {
                case 1:
                    System.out.print("Nombre: "); String nombre = scanner.nextLine();
                    System.out.print("Apellido: "); String apellido = scanner.nextLine();
                    System.out.print("Telefono: "); String telefono = scanner.nextLine();
                    System.out.print("Email: "); String email = scanner.nextLine();
                    System.out.print("Direccion: "); String direccion = scanner.nextLine();

                    clientes cliente = new clientes();
                    cliente.setNombre(nombre);
                    cliente.setApellido(apellido);
                    cliente.setTelefono(telefono);
                    cliente.setEmail(email);
                    cliente.setDireccion(direccion);
                    dao.crear(cliente);
                    System.out.println("Cliente creado con ID: " + cliente.getClienteID());
                    break;
                case 2:
                    System.out.print("ID: ");
                    clientes cliente2 = dao.leer(leerNumero(scanner));
                    System.out.println(cliente2 != null ? cliente2 : "No encontrado");
                    break;
                case 3:
                    List<clientes> clientes = dao.listar();
                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes");
                    } else {
                        clientes.forEach(System.out::println);
                    }
                    break;
                case 4:
                    System.out.print("ID a editar: ");
                    clientes cliente3 = dao.leer(leerNumero(scanner));
                    if (cliente3 != null) {
                        System.out.print("Nuevo nombre (" + cliente3.getNombre() + "): ");
                        String n = scanner.nextLine();
                        if (!n.isEmpty()) cliente3.setNombre(n);

                        System.out.print("Nuevo telefono (" + cliente3.getTelefono() + "): ");
                        String t = scanner.nextLine();
                        if (!t.isEmpty()) cliente3.setTelefono(t);

                        System.out.print("Nuevo email (" + cliente3.getEmail() + "): ");
                        String e = scanner.nextLine();
                        if (!e.isEmpty()) cliente3.setEmail(e);

                        dao.actualizar(cliente3);
                        System.out.println("Actualizado");
                    } else {
                        System.out.println("No encontrado");
                    }
                    break;
                case 5:
                    System.out.print("ID a eliminar: ");
                    int idEliminar = leerNumero(scanner);
                    dao.eliminar(idEliminar);
                    System.out.println("Eliminado");
                    break;
            }
        } while (op != 0);
    }

    private static void gestionarVehiculos(Scanner scanner, vehiculosDAO dao) {
        int op;
        do {
            System.out.println("\nVehiculos:");
            System.out.println("1. Nuevo");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Lista completa");
            System.out.println("4. Editar");
            System.out.println("5. Eliminar");
            System.out.println("0. Atras");
            System.out.print("Opcion: ");
            op = leerNumero(scanner);

            switch (op) {
                case 1:
                    System.out.print("ID cliente: "); int clienteId = leerNumero(scanner);
                    System.out.print("Marca: "); String marca = scanner.nextLine();
                    System.out.print("Placa: "); String placa = scanner.nextLine();
                    System.out.print("Color: "); String color = scanner.nextLine();
                    System.out.print("Tipo: "); String tipo = scanner.nextLine();

                    vehiculos vehiculo = new vehiculos();
                    vehiculo.setClienteID(clienteId);
                    vehiculo.setMarca(marca);
                    vehiculo.setPlaca(placa);
                    vehiculo.setColor(color);
                    vehiculo.setTipo(tipo);
                    dao.crear(vehiculo);
                    System.out.println("Vehiculo creado con ID: " + vehiculo.getVehiculoID());
                    break;
                case 2:
                    System.out.print("ID: ");
                    vehiculos vehiculo2 = dao.leer(leerNumero(scanner));
                    System.out.println(vehiculo2 != null ? vehiculo2 : "No encontrado");
                    break;
                case 3:
                    List<vehiculos> vehiculos = dao.listar();
                    if (vehiculos.isEmpty()) {
                        System.out.println("No hay vehiculos");
                    } else {
                        vehiculos.forEach(System.out::println);
                    }
                    break;


                case 4:
                    System.out.print("ID a editar: ");
                    vehiculos vehiculo3 = dao.leer(leerNumero(scanner));
                    if (vehiculo3 != null) {
                        System.out.print("Nueva marca (" + vehiculo3.getMarca() + "): ");
                        String m = scanner.nextLine();
                        if (!m.isEmpty()) vehiculo3.setMarca(m);

                        System.out.print("Nueva placa (" + vehiculo3.getPlaca() + "): ");
                        String p = scanner.nextLine();
                        if (!p.isEmpty()) vehiculo3.setPlaca(p);

                        System.out.print("Nuevo color (" + vehiculo3.getColor() + "): ");
                        String c = scanner.nextLine();
                        if (!c.isEmpty()) vehiculo3.setColor(c);

                        dao.actualizar(vehiculo3);
                        System.out.println("Actualizado");
                    } else {
                        System.out.println("No encontrado");
                    }
                    break;

                case 5:
                    System.out.print("ID a eliminar: ");
                    int idEliminar = leerNumero(scanner);
                    dao.eliminar(idEliminar);
                    System.out.println("Eliminado");
                    break;
            }
        } while (op != 0);
    }


    private static void gestionarServicios(Scanner scanner, serviciosDAO dao) {
        int op;
        do {
            System.out.println("\nServicios:");
            System.out.println("1. Nuevo");
            System.out.println("2. Buscar");
            System.out.println("3. Lista completa");
            System.out.println("4. Editar");
            System.out.println("5. Eliminar");
            System.out.println("0. Atras");
            System.out.print("Opcion: ");
            op = leerNumero(scanner);

            switch (op) {
                case 1:
                    System.out.print("Nombre: "); String nombre = scanner.nextLine();
                    System.out.print("Precio: "); double precio = leerDecimal(scanner);

                    servicios servicio = new servicios();
                    servicio.setNombre(nombre);
                    servicio.setPrecio(precio);
                    dao.crear(servicio);
                    System.out.println("Servicio creado con ID: " + servicio.getServicioID());
                    break;
                case 2:
                    System.out.print("ID: ");
                    servicios servicio2 = dao.leer(leerNumero(scanner));
                    System.out.println(servicio2 != null ? servicio2 : "No encontrado");
                    break;
                case 3:
                    List<servicios> servicios = dao.listar();
                    if (servicios.isEmpty()) {
                        System.out.println("No hay servicios");
                    } else {
                        servicios.forEach(System.out::println);
                    }
                    break;
                case 4:
                    System.out.print("ID a editar: ");
                    servicios servicio3 = dao.leer(leerNumero(scanner));
                    if (servicio3 != null) {
                        System.out.print("Nuevo nombre (" + servicio3.getNombre() + "): ");
                        String n = scanner.nextLine();
                        if (!n.isEmpty()) servicio3.setNombre(n);

                        System.out.print("Nuevo precio (" + servicio3.getPrecio() + "): ");
                        String p = scanner.nextLine();
                        if (!p.isEmpty()) servicio3.setPrecio(leerDecimal(p));

                        dao.actualizar(servicio3);
                        System.out.println("Actualizado");
                    } else {
                        System.out.println("No encontrado");
                    }
                    break;
                case 5:
                    System.out.print("ID a eliminar: ");
                    int idEliminar = leerNumero(scanner);
                    dao.eliminar(idEliminar);
                    System.out.println("Eliminado");
                    break;
            }
        } while (op != 0);
    }



    private static void gestionarRegistros(Scanner scanner, registrosLavadoDAO dao, vehiculosDAO vehDAO, serviciosDAO servDAO) {
        int op;
        do {
            System.out.println("\nRegistros:");
            System.out.println("1. Nuevo");
            System.out.println("2. Buscar");
            System.out.println("3. Lista completa");
            System.out.println("4. Editar");
            System.out.println("5. Eliminar");
            System.out.println("0. Atras");
            System.out.print("Opcion: ");
            op = leerNumero(scanner);

            switch (op) {
                case 1:
                    System.out.print("ID vehiculo: "); int idVeh = leerNumero(scanner);
                    System.out.print("ID servicio: "); int idServ = leerNumero(scanner);
                    System.out.print("Fecha (YYYY-MM-DD): "); String fechaStr = scanner.nextLine();
                    System.out.print("Hora inicio (HH:MM:SS): "); String inicioStr = scanner.nextLine();
                    System.out.print("Hora fin (HH:MM:SS): "); String finStr = scanner.nextLine();
                    System.out.print("Precio: "); double precio = leerDecimal(scanner);

                    registrosLavado registro = new registrosLavado();
                    registro.setVehiculoID(idVeh);
                    registro.setServicioID(idServ);
                    registro.setFechaLavado(Date.valueOf(fechaStr));
                    registro.setHoraInicio(Time.valueOf(inicioStr));
                    registro.setHoraFin(Time.valueOf(finStr));
                    registro.setPrecioTotal(precio);
                    dao.crear(registro);
                    System.out.println("Registro creado con ID: " + registro.getRegistroID());
                    break;
                case 2:
                    System.out.print("ID: ");
                    registrosLavado registro2 = dao.leer(leerNumero(scanner));
                    System.out.println(registro2 != null ? registro2 : "No encontrado");
                    break;
                case 3:
                    List<registrosLavado> registros = dao.listar();
                    if (registros.isEmpty()) {
                        System.out.println("No hay registros");
                    } else {
                        registros.forEach(System.out::println);
                    }
                    break;
                case 4:
                    System.out.print("ID a editar: ");
                    registrosLavado registro3 = dao.leer(leerNumero(scanner));
                    if (registro3 != null) {
                        System.out.print("Nueva fecha (" + registro3.getFechaLavado() + "): ");
                        String f = scanner.nextLine();
                        if (!f.isEmpty()) registro3.setFechaLavado(Date.valueOf(f));

                        System.out.print("Nuevo precio (" + registro3.getPrecioTotal() + "): ");
                        String p = scanner.nextLine();
                        if (!p.isEmpty()) registro3.setPrecioTotal(leerDecimal(p));

                        dao.actualizar(registro3);
                        System.out.println("Actualizado");
                    } else {
                        System.out.println("No encontrado");
                    }
                    break;
                case 5:
                    System.out.print("ID a eliminar: ");
                    int idEliminar = leerNumero(scanner);
                    dao.eliminar(idEliminar);
                    System.out.println("Eliminado");
                    break;
            }
        } while (op != 0);
    }

    private static void mostrarReportes(Scanner scanner, registrosLavadoDAO registroDAO, vehiculosDAO vehiculoDAO) {
        int op;
        do {
            System.out.println("\nReportes:");
            System.out.println("1. Registros por fecha");
            System.out.println("2. Lista completa de registros");
            System.out.println("0. Atras");
            System.out.print("Opcion: ");
            op = leerNumero(scanner);

            switch (op) {
                case 1:
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    String fechaStr = scanner.nextLine();
                    List<registrosLavado> registros = registroDAO.listar();
                    List<registrosLavado> registrosFecha = registros.stream()
                            .filter(r -> r.getFechaLavado().equals(Date.valueOf(fechaStr)))
                            .toList();
                    if (registrosFecha.isEmpty()) {
                        System.out.println("No hay registros para esa fecha");
                    } else {
                        registrosFecha.forEach(System.out::println);
                    }
                    break;
                case 2:
                    List<registrosLavado> todosRegistros = registroDAO.listar();
                    if (todosRegistros.isEmpty()) {
                        System.out.println("No hay registros");
                    } else {
                        todosRegistros.forEach(System.out::println);
                    }
                    break;
            }
        } while (op != 0);
    }



    private static int leerNumero(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un numero: ");
            }
        }
    }


    private static double leerDecimal(Scanner scanner) {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un numero decimal: ");
            }
        }
    }


    private static double leerDecimal(String valor) {
        try {
            return Double.parseDouble(valor);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}