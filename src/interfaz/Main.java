package interfaz;

import modelo.Material;
import modelo.Usuario;
import negocio.GestorReciclaje;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static GestorReciclaje gestor = new GestorReciclaje();

    public static void main(String[] args) {
        int opc = 0;
        String opcion;
        do {
            menuLogin();
            opcion = sc.nextLine();
            if(esEntero(opcion)){
                opc = Integer.parseInt(opcion);
            } else {
                System.out.println("Error: Ingrese un número válido.");
                opc = 0;
            }
            switch(opc){
                case 1: {
                    iniciarSesionCiudadano();
                } break;
                case 2: {
                    iniciarSesionAdmin();
                } break;
                case 3: {
                    registrarCiudadano();
                } break;
                case 4: {
                    olvideMiContrasena();
                } break;
                case 5: {
                    System.out.println("Gracias por usar el sistema de reciclaje.");
                } break;
                default: {
                    System.out.println("Opción inválida, ingrese un número del 1 al 5.");
                }
            }
        } while(opc != 5);
    }

    // ======= VALIDACIONES =======

    public static boolean esEntero(String texto){
        boolean valido = true;
        if(texto == null || texto.isBlank()){
            valido = false;
        } else {
            for(int i = 0; i < texto.length(); i++){
                char c = texto.charAt(i);
                if(!(c >= '0' && c <= '9')){
                    valido = false;
                    break;
                }
            }
        }
        return valido;
    }

    public static boolean esDecimal(String texto){
        boolean valido = true;
        int cantPuntos = 0;
        if(texto == null || texto.isBlank()){
            valido = false;
        } else {
            for(int i = 0; i < texto.length(); i++){
                char c = texto.charAt(i);
                if(c == '.'){
                    cantPuntos++;
                } else if(!(c >= '0' && c <= '9')){
                    valido = false;
                    break;
                }
            }
            if(cantPuntos > 1){
                valido = false;
            }
        }
        return valido;
    }

    public static String leerContrasena(String mensaje){
        System.out.print(mensaje);
        if(System.console() != null){
            char[] chars = System.console().readPassword();
            return new String(chars);
        } else {
            return sc.nextLine();
        }
    }

    // ======= MENÚS =======

    public static void menuLogin(){
        System.out.println("\n=============================");
        System.out.println("  SISTEMA DE RECICLAJE Y RECOMPENSAS");
        System.out.println("=============================");
        System.out.println("1. Iniciar sesión como ciudadano");
        System.out.println("2. Iniciar sesión como administrador");
        System.out.println("3. Registrarse");
        System.out.println("4. Olvidé mi contraseña");
        System.out.println("5. Salir");
        System.out.print("Ingrese una opción: ");
    }

    public static void menuCiudadano(){
        System.out.println("\n=============================");
        System.out.println("  MENÚ CIUDADANO");
        System.out.println("=============================");
        System.out.println("1. Ver mi perfil");
        System.out.println("2. Registrar entrega de material");
        System.out.println("3. Ver historial de entregas");
        System.out.println("4. Ver impacto ambiental");
        System.out.println("5. Ver catálogo de recompensas");
        System.out.println("6. Realizar canje");
        System.out.println("7. Ver mis canjes");
        System.out.println("8. Cerrar sesión");
        System.out.print("Ingrese una opción: ");
    }

    public static void menuAdministrador(){
        System.out.println("\n=============================");
        System.out.println("  MENÚ ADMINISTRADOR");
        System.out.println("=============================");
        System.out.println("1. Listar ciudadanos");
        System.out.println("2. Registrar entrega de material");
        System.out.println("3. Registrar recompensa");
        System.out.println("4. Actualizar recompensa");
        System.out.println("5. Ver catálogo de recompensas");
        System.out.println("6. Buscar recompensa por ID");
        System.out.println("7. Buscar recompensa por nombre");
        System.out.println("8. Agregar stock a recompensa");
        System.out.println("9. Dar de baja a ciudadano");
        System.out.println("10. Ver material reciclado por tipo");
        System.out.println("11. Ver registro completo de usuario");
        System.out.println("12. Ver historial de canjes general");
        System.out.println("13. Generar reporte general");
        System.out.println("14. Resetear contraseña de ciudadano");
        System.out.println("15. Cerrar sesión");
        System.out.print("Ingrese una opción: ");
    }

    // ======= LOGIN =======

    public static void iniciarSesionCiudadano(){
        System.out.print("Ingrese nombre de usuario: ");
        String nombreUsuario = sc.nextLine();
        String contrasena = leerContrasena("Ingrese contraseña: ");
        String rol = gestor.iniciarSesionCiudadano(nombreUsuario, contrasena);
        if(rol != null){
            System.out.println("Bienvenido al sistema.");
            menuCiudadanoOpciones();
        } else if(gestor.ciudadanoInactivo(nombreUsuario)){
            System.out.println("Este usuario se encuentra inactivo. Contacte al administrador.");
        } else {
            System.out.println("Usuario o contraseña incorrectos.");
        }
    }

    public static void iniciarSesionAdmin(){
        System.out.print("Ingrese nombre de usuario: ");
        String nombreUsuario = sc.nextLine();
        String contrasena = leerContrasena("Ingrese contraseña: ");
        String rol = gestor.iniciarSesionAdmin(nombreUsuario, contrasena);
        if(rol != null){
            System.out.println("Bienvenido, Administrador.");
            menuAdministradorOpciones();
        } else {
            System.out.println("Usuario o contraseña incorrectos.");
        }
    }

    // ======= REGISTRO =======

    public static void registrarCiudadano(){
        String nombreCompleto, cedula, correo, telefono, direccion, nombreUsuario, contrasena;

        do {
            System.out.print("Ingrese nombre completo: ");
            nombreCompleto = sc.nextLine();
            if(!Usuario.esNombreValido(nombreCompleto)){
                System.out.println("Error: El nombre solo puede contener letras y espacios.");
            }
        } while(!Usuario.esNombreValido(nombreCompleto));

        do {
            System.out.print("Ingrese cédula: ");
            cedula = sc.nextLine();
            if(!Usuario.esCedulaValida(cedula)){
                System.out.println(Usuario.mensajeErrorCedula(cedula));
            }
        } while(!Usuario.esCedulaValida(cedula));

        do {
            System.out.print("Ingrese correo: ");
            correo = sc.nextLine();
            if(!Usuario.esCorreoValido(correo)){
                System.out.println("Error: El correo debe contener @ y un punto.");
            }
        } while(!Usuario.esCorreoValido(correo));

        do {
            System.out.print("Ingrese teléfono (9 dígitos sin el 0 inicial): ");
            telefono = sc.nextLine();
            if(!esEntero(telefono) || telefono.length() != 9){
                System.out.println("Error: Ingrese 9 dígitos numéricos sin el 0 inicial.");
            }
        } while(!esEntero(telefono) || telefono.length() != 9);
        telefono = "0" + telefono;

        do {
            System.out.print("Ingrese dirección: ");
            direccion = sc.nextLine();
            if(!Usuario.esDireccionValida(direccion)){
                System.out.println("Error: La dirección no puede estar vacía y solo puede contener letras, números, espacios, guiones y puntos.");
            }
        } while(!Usuario.esDireccionValida(direccion));

        do {
            System.out.print("Ingrese nombre de usuario: ");
            nombreUsuario = sc.nextLine();
            if(!Usuario.esNombreUsuarioValido(nombreUsuario)){
                System.out.println("Error: El nombre de usuario no puede estar vacío.");
            }

        } while(!Usuario.esNombreUsuarioValido(nombreUsuario));

        do {
            contrasena = leerContrasena("Ingrese contraseña (mínimo 4 caracteres): ");
            if(!Usuario.esContrasenaValida(contrasena)){
                System.out.println("Error: La contraseña debe tener mínimo 4 caracteres.");
            }
        } while(!Usuario.esContrasenaValida(contrasena));

        try {
            System.out.println(gestor.registrarCiudadano(nombreCompleto, cedula,
                    correo, telefono, direccion, nombreUsuario, contrasena));
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void olvideMiContrasena(){
        String cedula;
        System.out.println("\n===OLVIDÉ MI CONTRASEÑA===");
        do {
            System.out.print("Ingrese su cédula (10 dígitos): ");
            cedula = sc.nextLine();
            if(!Usuario.esCedulaValida(cedula)){
                System.out.println(Usuario.mensajeErrorCedula(cedula));
            }
        } while(!Usuario.esCedulaValida(cedula));
        try {
            System.out.println(gestor.resetearContrasena(cedula));
            System.out.println("Su nueva contraseña es su número de cédula: " + cedula);
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ======= MENÚ CIUDADANO =======

    public static void menuCiudadanoOpciones(){
        int opc = 0;
        String opcion;
        do {
            menuCiudadano();
            opcion = sc.nextLine();
            if(esEntero(opcion)){
                opc = Integer.parseInt(opcion);
            } else {
                System.out.println("Error: Ingrese un número válido.");
                opc = 0;
            }
            switch(opc){
                case 1: {
                    try {
                        System.out.println(gestor.consultarPerfil(
                                gestor.getCiudadanoActivo().getCedula()));
                    } catch(Exception e){
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;
                case 2: {
                    registrarEntrega();
                } break;
                case 3: {
                    try {
                        System.out.println(gestor.consultarHistorialEntregas(
                                gestor.getCiudadanoActivo().getCedula()));
                    } catch(Exception e){
                        System.out.println("Error: " + e.getMessage());
                    }

                } break;
                case 4: {
                    try {
                        System.out.println(gestor.calcularImpactoAmbiental(
                                gestor.getCiudadanoActivo().getCedula()));
                    } catch(Exception e){
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;
                case 5: {
                    System.out.println(gestor.listarRecompensasDisponibles());
                } break;
                case 6: { realizarCanje();
                } break;
                case 7: {
                    try {
                        System.out.println(gestor.consultarHistorialCanjesCiudadano(
                                gestor.getCiudadanoActivo().getCedula()));
                    } catch(Exception e){
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;
                case 8: {
                    gestor.cerrarSesion();
                    System.out.println("Sesión cerrada correctamente.");
                } break;
                default: {
                    System.out.println("Opción inválida, ingrese un número del 1 al 8.");
                }
            }
        } while(opc != 8);
    }

    // ======= MENÚ ADMINISTRADOR =======

    public static void menuAdministradorOpciones(){
        int opc = 0;
        String opcion;
        do {
            menuAdministrador();
            opcion = sc.nextLine();
            if(esEntero(opcion)){
                opc = Integer.parseInt(opcion);
            } else {
                System.out.println("Error: Ingrese un número válido.");
                opc = 0;
            }
            switch(opc){
                case 1: {
                    System.out.println(gestor.listarCiudadanos());
                } break;
                case 2: { registrarEntradaAdmin(); } break;
                case 3: { registrarRecompensa(); } break;
                case 4: { actualizarRecompensa(); } break;
                case 5: {
                    System.out.println(gestor.consultarCatalogo());
                } break;
                case 6: { buscarRecompensa(); } break;
                case 7: { buscarRecompensaPorNombre(); } break;
                case 8: { agregarStock(); } break;
                case 9: { darDeBaja(); } break;
                case 10: {
                    System.out.println(gestor.reporteMaterialPorTipo());
                } break;
                case 11: { verRegistroUsuario(); } break;
                case 12: {
                    System.out.println(gestor.consultarHistorialCanjesGeneral());
                } break;
                case 13: {
                    System.out.println(gestor.generarReporte());
                } break;
                case 14: { resetearContrasena(); } break;
                case 15: {
                    gestor.cerrarSesion();
                    System.out.println("Sesión cerrada correctamente.");
                } break;
                default: {
                    System.out.println("Opción inválida, ingrese un número del 1 al 15.");
                }
            }
        } while(opc != 15);
    }

    // ======= OPERACIONES =======

    public static void registrarEntrega(){
        String tipoMaterial, peso;
        String cedula = gestor.getCiudadanoActivo().getCedula();

        System.out.println("Tipos de material: PLÁSTICO / VIDRIO / PAPEL / METAL / ELECTRÓNICO");
        do {
            System.out.print("Ingrese tipo de material: ");
            tipoMaterial = sc.nextLine();
            if(!Material.esTipoValido(tipoMaterial)){
                System.out.println("Error: Tipo inválido. Use PLÁSTICO, VIDRIO, PAPEL, METAL o ELECTRÓNICO.");
            }
        } while(!Material.esTipoValido(tipoMaterial));

        do {
            System.out.print("Ingrese peso en kg: ");
            peso = sc.nextLine();
            if(!esDecimal(peso) || Double.parseDouble(peso) <= 0){
                System.out.println("Error: El peso debe ser un número mayor a 0.");
            }
        } while(!esDecimal(peso) || Double.parseDouble(peso) <= 0);
        try {
            System.out.println(gestor.registrarEntrega(cedula, tipoMaterial,
                    Double.parseDouble(peso)));
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void registrarEntradaAdmin(){
        String cedula, tipoMaterial, peso;

        do {
            System.out.print("Ingrese cédula del ciudadano: ");
            cedula = sc.nextLine();
            if(!Usuario.esCedulaValida(cedula)){
                System.out.println(Usuario.mensajeErrorCedula(cedula));
            }
        } while(!Usuario.esCedulaValida(cedula));

        System.out.println("Tipos de material: PLÁSTICO / VIDRIO / PAPEL / METAL / ELECTRÓNICO");
        do {
            System.out.print("Ingrese tipo de material: ");
            tipoMaterial = sc.nextLine();
            if(!Material.esTipoValido(tipoMaterial)){
                System.out.println("Error: Tipo inválido. Use PLÁSTICO, VIDRIO, PAPEL, METAL o ELECTRÓNICO.");
            }
        } while(!Material.esTipoValido(tipoMaterial));

        do {
            System.out.print("Ingrese peso en kg: ");
            peso = sc.nextLine();
            if(!esDecimal(peso) || Double.parseDouble(peso) <= 0){
                System.out.println("Error: El peso debe ser un número mayor a 0.");
            }
        } while(!esDecimal(peso) || Double.parseDouble(peso) <= 0);
        try {
            System.out.println(gestor.registrarEntrega(cedula, tipoMaterial,
                    Double.parseDouble(peso)));
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void realizarCanje(){
        String id;
        System.out.println(gestor.listarRecompensasDisponibles());
        do {
            System.out.print("Ingrese ID de la recompensa a canjear: ");
            id = sc.nextLine();
            if(!esEntero(id)){
                System.out.println("Error: El ID debe ser un número entero.");
            }
        } while(!esEntero(id));
        try {
            System.out.println(gestor.realizarCanje(
                    gestor.getCiudadanoActivo().getCedula(),
                    Integer.parseInt(id)));
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void registrarRecompensa(){
        String nombre, descripcion, categoria, puntos, stock;

        do {
            System.out.print("Ingrese nombre de la recompensa: ");
            nombre = sc.nextLine();
            if(nombre.isBlank()){
                System.out.println("Error: El nombre no puede estar vacío.");
            }
        } while(nombre.isBlank());

        do {
            System.out.print("Ingrese descripción: ");
            descripcion = sc.nextLine();
            if(descripcion.isBlank()){
                System.out.println("Error: La descripción no puede estar vacía.");
            }
        } while(descripcion.isBlank());

        System.out.println("Categorías: PRODUCTO / DESCUENTO / EXPERIENCIA");
        do {
            System.out.print("Ingrese categoría: ");
            categoria = sc.nextLine();
            if(!categoria.equalsIgnoreCase("PRODUCTO") &&
                    !categoria.equalsIgnoreCase("DESCUENTO") &&
                    !categoria.equalsIgnoreCase("EXPERIENCIA")){
                System.out.println("Error: Use PRODUCTO, DESCUENTO o EXPERIENCIA.");
            }
        } while(!categoria.equalsIgnoreCase("PRODUCTO") &&
                !categoria.equalsIgnoreCase("DESCUENTO") &&
                !categoria.equalsIgnoreCase("EXPERIENCIA"));

        do {
            System.out.print("Ingrese puntos requeridos: ");
            puntos = sc.nextLine();
            if(!esEntero(puntos) || Integer.parseInt(puntos) <= 0){
                System.out.println("Error: Los puntos deben ser un número entero mayor a 0.");
            }
        } while(!esEntero(puntos) || Integer.parseInt(puntos) <= 0);

        do {
            System.out.print("Ingrese stock disponible: ");
            stock = sc.nextLine();
            if(!esEntero(stock) || Integer.parseInt(stock) <= 0){
                System.out.println("Error: El stock debe ser un número entero mayor a 0.");
            }
        } while(!esEntero(stock) || Integer.parseInt(stock) <= 0);

        System.out.println(gestor.registrarRecompensa(nombre, descripcion,
                categoria, Integer.parseInt(puntos), Integer.parseInt(stock)));
    }

    public static void actualizarRecompensa(){
        String id, nombre, descripcion, puntos, stock;

        System.out.println(gestor.consultarCatalogo());

        do {
            System.out.print("Ingrese ID de la recompensa a actualizar: ");
            id = sc.nextLine();
            if(!esEntero(id)){
                System.out.println("Error: El ID debe ser un número entero.");
            }
        } while(!esEntero(id));

        System.out.print("Ingrese nuevo nombre (Enter para no cambiar): ");
        nombre = sc.nextLine();

        System.out.print("Ingrese nueva descripción (Enter para no cambiar): ");
        descripcion = sc.nextLine();

        do {
            System.out.print("Ingrese nuevos puntos requeridos (0 para no cambiar): ");
            puntos = sc.nextLine();
            if(!esEntero(puntos)){
                System.out.println("Error: Los puntos deben ser un número entero.");
            }
        } while(!esEntero(puntos));

        do {
            System.out.print("Ingrese nuevo stock (0 para no cambiar): ");
            stock = sc.nextLine();
            if(!esEntero(stock)){
                System.out.println("Error: El stock debe ser un número entero.");
            }
        } while(!esEntero(stock));

        try {
            System.out.println(gestor.actualizarRecompensa(Integer.parseInt(id),
                    nombre, descripcion, Integer.parseInt(puntos), Integer.parseInt(stock)));
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void buscarRecompensa(){
        String id;
        do {
            System.out.print("Ingrese ID de la recompensa a buscar: ");
            id = sc.nextLine();
            if(!esEntero(id)){
                System.out.println("Error: El ID debe ser un número entero.");
            }
        } while(!esEntero(id));
        try {
            System.out.println(gestor.buscarRecompensaPorId(Integer.parseInt(id)));
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void buscarRecompensaPorNombre(){
        String nombre;
        do {
            System.out.print("Ingrese nombre de la recompensa: ");
            nombre = sc.nextLine();
            if(nombre.isBlank()){
                System.out.println("Error: El nombre no puede estar vacío.");
            }
        } while(nombre.isBlank());
        try {
            System.out.println(gestor.buscarRecompensaPorNombre(nombre));
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void agregarStock(){
        String id, cantidad;
        System.out.println(gestor.consultarCatalogo());
        do {
            System.out.print("Ingrese ID de la recompensa: ");
            id = sc.nextLine();
            if(!esEntero(id)){
                System.out.println("Error: El ID debe ser un número entero.");
            }
        } while(!esEntero(id));

        do {
            System.out.print("Ingrese cantidad a agregar al stock: ");
            cantidad = sc.nextLine();
            if(!esEntero(cantidad) || Integer.parseInt(cantidad) <= 0){
                System.out.println("Error: La cantidad debe ser un número entero mayor a 0.");
            }
        } while(!esEntero(cantidad) || Integer.parseInt(cantidad) <= 0);

        try {
            System.out.println(gestor.agregarStock(Integer.parseInt(id),
                    Integer.parseInt(cantidad)));
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void darDeBaja(){
        String cedula;
        System.out.println(gestor.listarCiudadanos());
        do {
            System.out.print("Ingrese cédula del ciudadano a dar de baja: ");
            cedula = sc.nextLine();
            if(!Usuario.esCedulaValida(cedula)){
                System.out.println(Usuario.mensajeErrorCedula(cedula));
            }
        } while(!Usuario.esCedulaValida(cedula));
        try {
            System.out.println(gestor.darDeBaja(cedula));
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void verRegistroUsuario(){
        String cedula;
        System.out.println(gestor.listarCiudadanos());
        do {
            System.out.print("Ingrese cédula del ciudadano: ");
            cedula = sc.nextLine();
            if(!Usuario.esCedulaValida(cedula)){
                System.out.println(Usuario.mensajeErrorCedula(cedula));
            }
        } while(!Usuario.esCedulaValida(cedula));
        try {
            System.out.println(gestor.consultarRegistroCompletoUsuario(cedula));
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void resetearContrasena(){
        String cedula;
        System.out.println(gestor.listarCiudadanos());

        do {
            System.out.print("Ingrese cédula del ciudadano: ");
            cedula = sc.nextLine();
            if(!Usuario.esCedulaValida(cedula)){
                System.out.println(Usuario.mensajeErrorCedula(cedula));
            }
        } while(!Usuario.esCedulaValida(cedula));
        try {
            System.out.println(gestor.resetearContrasena(cedula));
            System.out.println("La nueva contraseña del ciudadano es su número de cédula.");
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
