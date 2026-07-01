package negocio;
import modelo.Canje;
import modelo.Ciudadano;
import modelo.Entrega;
import modelo.Recompensa;
import java.util.ArrayList;
import java.util.List;

public class GestorCanjes {
    private List<Canje> canjes;

    public GestorCanjes(){
        canjes = new ArrayList<>();
    }

    public List<Canje> getCanjes(){
        return canjes;
    }

    public String realizarCanje(Ciudadano ciudadano, Recompensa recompensa) throws Exception {
        if(ciudadano == null){
            throw new Exception("Ciudadano no encontrado.");
        }
        if(!ciudadano.estaActivo()){
            throw new Exception("El ciudadano se encuentra inactivo.");
        }
        if(recompensa == null){
            throw new Exception("Recompensa no encontrada.");
        }
        if(!recompensa.verificarStock()){
            throw new Exception("Recompensa agotada temporalmente.");
        }
        if(ciudadano.getPuntos() < recompensa.getPuntosRequeridos()){
            int faltante = recompensa.getPuntosRequeridos() - ciudadano.getPuntos();
            throw new Exception("Puntos insuficientes. Te faltan " + faltante +
                    " puntos para esta recompensa.");
        }
        Canje nuevo = new Canje(ciudadano, recompensa);
        String resultado = nuevo.realizarCanje();
        canjes.add(nuevo);
        return resultado;
    }

    public String consultarHistorialCiudadano(Ciudadano ciudadano){
        if(ciudadano == null){
            return "Error: Ciudadano no encontrado.";
        }
        String historial = "===HISTORIAL DE CANJES===\n";
        boolean tieneCanjes = false;
        int totalPuntosDescontados = 0;

        for(Canje c : canjes){
            if(c.getCiudadano().getCedula().equals(ciudadano.getCedula())){
                historial += c.toString() + "\n-----------\n";
                totalPuntosDescontados += c.getPuntosDescontados();
                tieneCanjes = true;
            }
        }
        if(!tieneCanjes){
            return "No hay canjes registrados para este ciudadano.";
        }
        historial += "Total puntos descontados: " + totalPuntosDescontados;
        return historial;
    }

    public String consultarHistorialGeneral(){
        if(canjes.isEmpty()){
            return "No hay canjes registrados en el sistema.";
        }
        String historial = "===HISTORIAL GENERAL DE CANJES===\n";
        for(Canje c : canjes){
            historial += c.toString() + "\n-----------\n";
        }
        return historial;
    }

    public String generarReporte(GestorEntregas gestorEntregas,
                                 GestorCiudadanos gestorCiudadanos,
                                 GestorRecompensas gestorRecompensas){
        if(gestorCiudadanos.getCiudadanos().isEmpty()){
            return "No hay datos suficientes para generar el reporte.";
        }

        String reporte = "===REPORTE GENERAL DEL PROGRAMA===\n";

        // total kg reciclados por tipo
        reporte += gestorEntregas.reporteMaterialPorTipo() + "\n";

        // CO2 total evitado
        double totalKg = 0;
        for(Entrega e : gestorEntregas.getEntregas()){
            totalKg += e.getPesoKg();
        }
        double co2Total = totalKg * 1.5;
        double arbolesTotal = co2Total / 21;
        reporte += "\nCO2 total evitado: " + co2Total + " kg";
        reporte += "\nEquivalente a: " + String.format("%.2f", arbolesTotal) +
                " árboles salvados\n";

        // top 5 ciudadanos con más puntos
        reporte += "\n===TOP 5 CIUDADANOS===\n";
        List<Ciudadano> ciudadanos = gestorCiudadanos.getCiudadanos();
        List<Ciudadano> copia = new ArrayList<>(ciudadanos);
        int limite = Math.min(5, copia.size());
        for(int i = 0; i < limite; i++){
            int indiceMayor = i;
            for(int j = i + 1; j < copia.size(); j++){
                if(copia.get(j).getPuntos() > copia.get(indiceMayor).getPuntos()){
                    indiceMayor = j;
                }
            }
            Ciudadano temp = copia.get(i);
            copia.set(i, copia.get(indiceMayor));
            copia.set(indiceMayor, temp);
            reporte += (i + 1) + ". " + copia.get(i).getNombreCompleto() +
                    " — " + copia.get(i).getPuntos() + " puntos — " +
                    copia.get(i).getNivel() + "\n";
        }

        // recompensa más canjeada
        reporte += "\n===RECOMPENSA MÁS CANJEADA===\n";
        if(canjes.isEmpty()){
            reporte += "No hay canjes registrados aún.\n";
        } else {
            Recompensa masCanjada = null;
            int maxVeces = 0;
            for(Recompensa r : gestorRecompensas.getRecompensas()){
                int veces = 0;
                for(Canje c : canjes){
                    if(c.getRecompensa().getIdRecompensa() == r.getIdRecompensa()){
                        veces++;
                    }
                }
                if(veces > maxVeces){
                    maxVeces = veces;
                    masCanjada = r;
                }
            }
            if(masCanjada != null){
                reporte += masCanjada.getNombre() + " — canjeada " +
                        maxVeces + " veces\n";
            }
        }

        return reporte;
    }

}
