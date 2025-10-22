import java.util.Set;

public class Main {
    public static final int NUM_ZONAS = 20;
    public static void main(String[] args) {
        //Creamos una instancia de ResultadosEncuesta, esta tiene como atributos dos HashMap
        ResultadosEncuesta resultados = new ResultadosEncuesta();
        Thread[] encuestadores = new Thread[NUM_ZONAS];
        //Creamos tantos encuestadores como zonas y los almacenamos en una Array de hilos
        for (int i = 0; i < NUM_ZONAS; i++) {
            Thread encuestador = new Thread(
                    //Justo aquí se crean los hilos con sus IDs
                    new EncuestadorZona("zona" + (i + 1), resultados)
            );
            //Metemos al nuevo encuestador en la Array de hilos:
            encuestadores[i] = encuestador;
        }
        for (Thread encuestador : encuestadores) { // Lanza hilos
            encuestador.start();
        }
        for (Thread encuestador : encuestadores) { // Espera que terminen
            try {
                encuestador.join();
            } catch (InterruptedException ex) {}
        }

        //A PARTIR DE AQUÍ TODOS LOS HILOS HAN ACABADO Y SE IMPRIMEN LOS DATOS RECOGIDOS

        //Aquí imprimimos los datos por cada zona:
        System.out.println("Encuestados por zonas");
        Set<String> zonas = resultados.obtenZonas();
        int granTotalPorZonas = 0; //Votos totales por zona incluyendo las 10 respuestas posibles:
        //Imprime las zonas individualmente recorriendo el KeySet
        for (String zona : zonas) {
            int totalParaZona = resultados.obtenNumRespuestasZona(zona);
            System.out.printf("%s %d\n", zona, totalParaZona);
            granTotalPorZonas += totalParaZona;
        }
        System.out.printf("TOTAL %d\n", granTotalPorZonas);

        //Aquí imprimimos los datos por cada respuesta repitiendo el mismo proceso
        System.out.println("Encuestados por respuesta:");
        Set<String> respuestas = resultados.obtenRespuestas();
        int granTotalPorRespuestas = 0;
        for (String respuesta : respuestas) {
            int totalParaRespuesta = resultados.obtenNumRespuestas(respuesta);
            System.out.printf("%s %d\n", respuesta, totalParaRespuesta);
            granTotalPorRespuestas += totalParaRespuesta;
        }
        System.out.printf("TOTAL %d\n", granTotalPorRespuestas);
    }
}