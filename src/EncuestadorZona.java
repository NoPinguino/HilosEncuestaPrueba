import java.util.Random;

class EncuestadorZona implements Runnable {
    private final String idZona;
    private final ResultadosEncuesta resultados;

    EncuestadorZona(String idZona, ResultadosEncuesta resultados) {
        this.idZona = idZona;
        this.resultados = resultados;
    }

    @Override
    public void run() {
        System.out.printf(">>Encuestador por zona %s comienza.\n", this.idZona);
        Random r = new Random();
        int numRespuestas = 100 + r.nextInt(200 - 100) + 1;
        for (int i = 0; i < numRespuestas; i++) {
            int resp = r.nextInt(10); // Respuesta 0 a 9, o NS/NC
            String respuesta = null;
            if (resp != 9) respuesta = "" + resp;
            if (resp == 9) respuesta = "NS/NC";
            this.resultados.anotaRespuestas(this.idZona, respuesta);
        }
        System.out.printf("##Encuestador zona %s termina.\n", this.idZona);
    }
}