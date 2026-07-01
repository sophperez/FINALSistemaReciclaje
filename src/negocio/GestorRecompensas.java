package negocio;
import modelo.Ciudadano;
import modelo.Recompensa;
import java.util.ArrayList;
import java.util.List;

public class GestorRecompensas {
    private List<Recompensa> recompensas;

    public GestorRecompensas(){
        recompensas = new ArrayList<>();
    }

    public List<Recompensa> getRecompensas(){
        return recompensas;
    }

    public Recompensa buscarPorId(int idRecompensa){
        for(Recompensa r : recompensas){
            if(r.getIdRecompensa() == idRecompensa){
                return r;
            }
        }
        return null;
    }

    public String registrarRecompensa(String nombre, String descripcion,
                                      String categoria, int puntosRequeridos,
                                      int stock){
        Recompensa nueva = new Recompensa(nombre, descripcion, categoria,
                puntosRequeridos, stock);
        recompensas.add(nueva);
        return "Recompensa agregada exitosamente al catálogo.";
    }

    public String actualizarRecompensa(int idRecompensa, String nombre, String descripcion,
                                       int puntosRequeridos, int stock) throws Exception {
        Recompensa r = buscarPorId(idRecompensa);
        if(r == null){
            throw new Exception("Recompensa no encontrada.");
        }
        if(!nombre.isBlank()) {
            r.setNombre(nombre);
        }
        if(!descripcion.isBlank()){
            r.setDescripcion(descripcion);
        }
        if(puntosRequeridos > 0){
            r.setPuntosRequeridos(puntosRequeridos);
        }
        if(stock > 0){
            r.setStock(stock);
        }
        return "Recompensa actualizada correctamente.";
    }

    public Recompensa buscarPorNombre(String nombre){
        for(Recompensa r : recompensas){
            if(r.getNombre().equalsIgnoreCase(nombre)){
                return r;
            }
        }
        return null;
    }

    public String agregarStock(int idRecompensa, int cantidadAgregar){
        Recompensa r = buscarPorId(idRecompensa);
        if(r == null){
            return "Error: Recompensa no encontrada.";
        }
        if(cantidadAgregar <= 0){
            return "Error: La cantidad a agregar debe ser mayor a 0.";
        }
        r.setStock(r.getStock() + cantidadAgregar);
        return "Stock actualizado. Nuevo stock: " + r.getStock();
    }


    public String consultarCatalogo(){
        if(recompensas.isEmpty()){
            return "No hay recompensas registradas en el catálogo.";
        }
        String catalogo = "===CATÁLOGO DE RECOMPENSAS===\n";
        for(Recompensa r : recompensas){
            catalogo += r.toString() + "\n-----------\n";
        }
        return catalogo;
    }

    public String verificarElegibilidad(Ciudadano ciudadano, int idRecompensa) throws Exception {
        Recompensa r = buscarPorId(idRecompensa);
        if(r == null){
            throw new Exception("Recompensa no encontrada.");
        }
        if(!r.verificarStock()){
            throw new Exception("Recompensa agotada temporalmente.");
        }
        if(ciudadano.getPuntos() < r.getPuntosRequeridos()){
            int faltante = r.getPuntosRequeridos() - ciudadano.getPuntos();
            throw new Exception("Puntos insuficientes. Te faltan " + faltante +
                    " puntos para esta recompensa.");
        }
        return "ELEGIBLE";
    }
}
