import java.util.HashMap;
import java.util.Set;

class ResultadosEncuesta {
    private final HashMap<String, Integer> totalPorRespuesta = new HashMap<>();
    private final HashMap<String, Integer> totalPorZona = new HashMap<>();

    // Suma uno a nÃºmero de respuestas para la zona y para la respuesta
    synchronized public void anotaRespuestas(String idZona, String respuesta) {
        Integer numResValor = this.totalPorRespuesta.get(respuesta);
        numResValor = numResValor == null ? 1 : numResValor + 1;
        this.totalPorRespuesta.put(respuesta, numResValor);

        Integer numResZona = this.totalPorZona.get(idZona);
        numResZona = numResZona == null ? 1 : numResZona + 1;
        this.totalPorZona.put(idZona, numResZona);
    }

    synchronized public Set<String> obtenZonas() {
        return this.totalPorZona.keySet();
    }

    synchronized public Set<String> obtenRespuestas() {
        return this.totalPorRespuesta.keySet();
    }

    synchronized public int obtenNumRespuestasZona(String zona) {
        return this.totalPorZona.get(zona);
    }

    synchronized public int obtenNumRespuestas(String respuesta) {
        return this.totalPorRespuesta.get(respuesta);
    }
}

