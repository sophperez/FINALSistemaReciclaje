package negocio;
import modelo.Administrador;
import modelo.Ciudadano;
import modelo.Material;
import modelo.Recompensa;
import java.util.Iterator;
import java.util.List;

public class GestorReciclaje {
    private GestorCiudadanos gestorCiudadanos;
    private GestorEntregas gestorEntregas;
    private GestorRecompensas gestorRecompensas;
    private GestorCanjes gestorCanjes;
    private Administrador administrador;
    private Ciudadano ciudadanoActivo;

    public GestorReciclaje(){
        gestorCiudadanos = new GestorCiudadanos();
        gestorEntregas = new GestorEntregas();
        gestorRecompensas = new GestorRecompensas();
        gestorCanjes = new GestorCanjes();
        administrador = new Administrador("Bernarda Sandoval",
                "1713175071", "bernarda.sandoval@reciclaje.com",
                "0998765432", "Av. Amazonas N34-56", "admin", "admin1234");
        ciudadanoActivo = null;
        cargarDatosQuemados();
    }

    private void cargarDatosQuemados(){
        try{
        gestorCiudadanos.registrarCiudadano("Genesis Barreiro", "1710034065",
                "genesis.barreiro@hotmail.com", "0991234567", "Av. Amazonas N12-34",
                "gene_barreiro", "gene1234");
        gestorCiudadanos.registrarCiudadano("Tabatha Flores", "1706892351",
                "tabatha.flores@gmail.com", "0987654321", "Calle Sucre 45-67",
                "taba_flores", "taba1234");
        gestorCiudadanos.registrarCiudadano("Naomi Jaya", "1701892356",
                "naomi.jaya@hotmail.com", "0976543210", "Av. 6 de Diciembre N23-45",
                "nao_jaya", "nao1234");
        gestorCiudadanos.registrarCiudadano("Sophia Perez", "1709567836",
                "sophia.perez@gmail.com", "0965432109", "Calle Patria 78-90",
                "soph_perez", "soph123");
        gestorCiudadanos.registrarCiudadano("Teresa Vega", "1703245686",
                "teresa.vega@outlook.com", "0954321098", "Av. Republica E4-56",
                "tere_vega", "tere123");
        gestorCiudadanos.registrarCiudadano("Juan Castillo", "1723456784",
                "juan.castillo@hotmail.com", "0943210987", "Calle Veintimilla 34-12",
                "juan_castillo", "juan123");
        gestorCiudadanos.registrarCiudadano("Valeria Rios", "0102816311",
                "valeria.rios@gmail.com", "0932109876", "Av. Colon N15-78",
                "valeria_rios", "valeria123");

        gestorRecompensas.registrarRecompensa("Bolsa ecologica",
                "Bolsa reutilizable de tela", "PRODUCTO", 100, 10);
        gestorRecompensas.registrarRecompensa("Descuento supermercado",
                "Descuento del diez por ciento", "DESCUENTO", 500, 5);
        gestorRecompensas.registrarRecompensa("Entrada al cine",
                "Una entrada para cualquier funcion", "EXPERIENCIA", 1000, 3);
        gestorRecompensas.registrarRecompensa("Kit de reciclaje",
                "Kit con bolsas y contenedores", "PRODUCTO", 300, 8);
        gestorRecompensas.registrarRecompensa("Vale de transporte",
                "Vale para transporte publico", "DESCUENTO", 750, 4);

        Ciudadano c1 = gestorCiudadanos.buscarPorCedula("1710034065");
        gestorEntregas.registrarEntrega(c1, new Material("METAL"), 50);
        gestorEntregas.registrarEntrega(c1, new Material("ELECTRONICO"), 30);
        gestorEntregas.registrarEntrega(c1, new Material("PLASTICO"), 20);

        Ciudadano c2 = gestorCiudadanos.buscarPorCedula("1706892351");
        gestorEntregas.registrarEntrega(c2, new Material("METAL"), 20);
        gestorEntregas.registrarEntrega(c2, new Material("PLASTICO"), 30);
        gestorEntregas.registrarEntrega(c2, new Material("VIDRIO"), 15);

        Ciudadano c3 = gestorCiudadanos.buscarPorCedula("1701892356");
        gestorEntregas.registrarEntrega(c3, new Material("PAPEL"), 30);
        gestorEntregas.registrarEntrega(c3, new Material("PLASTICO"), 20);

        Ciudadano c4 = gestorCiudadanos.buscarPorCedula("1709567836");
        gestorEntregas.registrarEntrega(c4, new Material("VIDRIO"), 40);
        gestorEntregas.registrarEntrega(c4, new Material("PAPEL"), 20);

        Ciudadano c5 = gestorCiudadanos.buscarPorCedula("1703245686");
        gestorEntregas.registrarEntrega(c5, new Material("PLASTICO"), 5);

        Ciudadano c6 = gestorCiudadanos.buscarPorCedula("1723456784");
        gestorEntregas.registrarEntrega(c6, new Material("PAPEL"), 10);

        // canjes de prueba
        Recompensa r1 = gestorRecompensas.buscarPorId(1);
        Recompensa r2 = gestorRecompensas.buscarPorId(2);
        gestorCanjes.realizarCanje(c1, r1);
        gestorCanjes.realizarCanje(c1, r2);
        gestorCanjes.realizarCanje(c2, r1);
    }catch (Exception e){
            System.out.println("Error cargando datos: " +e.getMessage());
        }
    }

    // ======= AUTENTICACIÓN =======

    public String iniciarSesionCiudadano(String nombreUsuario, String contrasena){
        Ciudadano c = gestorCiudadanos.iniciarSesion(nombreUsuario, contrasena);
        if(c != null){
            ciudadanoActivo = c;
            return "CIUDADANO";
        }
        return null;
    }

    public String iniciarSesionAdmin(String nombreUsuario, String contrasena){
        if(administrador.iniciarSesion(nombreUsuario, contrasena)){
            return "ADMINISTRADOR";
        }
        return null;
    }

    public void cerrarSesion(){
        ciudadanoActivo = null;
    }

    public Ciudadano getCiudadanoActivo(){
        return ciudadanoActivo;
    }

    // ======= MÓDULO 1: CIUDADANOS =======

    public String registrarCiudadano(String nombreCompleto, String cedula,
                                     String correo, String telefono, String direccion,
                                     String nombreUsuario, String contrasena) throws Exception {
        return gestorCiudadanos.registrarCiudadano(nombreCompleto, cedula,
                correo, telefono, direccion, nombreUsuario, contrasena);
    }

    public String consultarPerfil(String cedula) throws Exception {
        return gestorCiudadanos.consultarPerfil(cedula);
    }

    public String darDeBaja(String cedula) throws Exception {
        if(ciudadanoTieneActividad(cedula)){
            return "No se puede dar de baja al ciudadano porque tiene entregas o canjes registrados.";
        }
        return gestorCiudadanos.darDeBaja(cedula);
    }

    public boolean ciudadanoInactivo(String nombreUsuario){
        return gestorCiudadanos.ciudadanoInactivo(nombreUsuario);
    }

    public boolean ciudadanoTieneActividad(String cedula){
        Ciudadano c = gestorCiudadanos.buscarPorCedula(cedula);
        if(c == null) return false;
        String historialEntregas = gestorEntregas.consultarHistorial(c);
        if(!historialEntregas.contains("No hay")){
            return true;
        }
        String historialCanjes = gestorCanjes.consultarHistorialCiudadano(c);
        if(!historialCanjes.contains("No hay")){
            return true;
        }
        return false;
    }

    public String listarCiudadanos(){
        return gestorCiudadanos.listarCiudadanos();
    }

    public String resetearContrasena(String cedula) throws Exception {
        return gestorCiudadanos.resetearContrasena(cedula);
    }

    // ======= MÓDULO 2: ENTREGAS =======

    public String registrarEntrega(String cedula, String tipoMaterial,
                                   double pesoKg) throws Exception {
        Ciudadano c = gestorCiudadanos.buscarPorCedula(cedula);
        if(c == null){
            throw new Exception("Ciudadano no encontrado.");
        }
        Material material = new Material(tipoMaterial);
        return gestorEntregas.registrarEntrega(c, material, pesoKg);
    }

    public String consultarHistorialEntregas(String cedula) throws Exception {
        Ciudadano c = gestorCiudadanos.buscarPorCedula(cedula);
        if(c == null){
            throw new Exception("Ciudadano no encontrado.");
        }
        return gestorEntregas.consultarHistorial(c);
    }

    public String calcularImpactoAmbiental(String cedula) throws Exception {
        Ciudadano c = gestorCiudadanos.buscarPorCedula(cedula);
        if(c == null){
            throw new Exception("Ciudadano no encontrado.");
        }
        return gestorEntregas.calcularImpactoAmbiental(c);
    }

    public String reporteMaterialPorTipo(){
        return gestorEntregas.reporteMaterialPorTipo();
    }

    // ======= MÓDULO 3: RECOMPENSAS =======

    public String registrarRecompensa(String nombre, String descripcion,
                                      String categoria, int puntosRequeridos,
                                      int stock){
        return gestorRecompensas.registrarRecompensa(nombre, descripcion,
                categoria, puntosRequeridos, stock);
    }

    public String actualizarRecompensa(int idRecompensa, String nombre, String descripcion,
                                       int puntosRequeridos, int stock) throws Exception {
        return gestorRecompensas.actualizarRecompensa(idRecompensa, nombre,
                descripcion, puntosRequeridos, stock);
    }

    public String consultarCatalogo(){

        return gestorRecompensas.consultarCatalogo();
    }

    public String buscarRecompensaPorId(int idRecompensa) throws Exception {
        Recompensa r = gestorRecompensas.buscarPorId(idRecompensa);
        if(r == null){
            throw new Exception("Recompensa no encontrada.");
        }
        return r.toString();
    }

    public String buscarRecompensaPorNombre(String nombre){
        Recompensa r = gestorRecompensas.buscarPorNombre(nombre);
        if(r == null){
            return "Error: Recompensa no encontrada.";
        }
        return r.toString();
    }

    public String agregarStock(int idRecompensa, int cantidad){
        return gestorRecompensas.agregarStock(idRecompensa, cantidad);
    }

    public String listarRecompensasDisponibles(){
        List<Recompensa> recompensas = gestorRecompensas.getRecompensas();
        if(recompensas.isEmpty()){
            return "No hay recompensas registradas en el catálogo.";
        }
        String lista = "===RECOMPENSAS DISPONIBLES===\n";
        Iterator<Recompensa> it = recompensas.iterator();
        while(it.hasNext()){
            Recompensa r = it.next();
            if(r.verificarStock()){
                lista += r.toString() + "\n-----------\n";
            }
        }
        return lista;
    }

    // ======= MÓDULO 4: CANJES =======

    public String realizarCanje(String cedula, int idRecompensa) throws Exception {
        Ciudadano c = gestorCiudadanos.buscarPorCedula(cedula);
        if(c == null){
            throw new Exception("Ciudadano no encontrado.");
        }
        Recompensa r = gestorRecompensas.buscarPorId(idRecompensa);
        if(r == null){
            throw new Exception("Recompensa no encontrada.");
        }
        return gestorCanjes.realizarCanje(c, r);
    }

    public String consultarHistorialCanjesCiudadano(String cedula) throws Exception {
        Ciudadano c = gestorCiudadanos.buscarPorCedula(cedula);
        if(c == null){
            throw new Exception("Ciudadano no encontrado.");
        }
        return gestorCanjes.consultarHistorialCiudadano(c);
    }

    public String consultarHistorialCanjesGeneral(){
        return gestorCanjes.consultarHistorialGeneral();
    }

    public String generarReporte(){
        return gestorCanjes.generarReporte(gestorEntregas,
                gestorCiudadanos, gestorRecompensas);
    }

    public String consultarRegistroCompletoUsuario(String cedula) throws Exception {
        Ciudadano c = gestorCiudadanos.buscarPorCedula(cedula);
        if(c == null){
            throw new Exception("Ciudadano no encontrado.");
        }
        String registro = c.toString() + "\n\n";
        registro += gestorEntregas.consultarHistorial(c) + "\n\n";
        registro += gestorCanjes.consultarHistorialCiudadano(c);
        return registro;
    }

    public String listarTodasLasEntregas(){
        return gestorEntregas.listarTodasLasEntregas();
    }
}