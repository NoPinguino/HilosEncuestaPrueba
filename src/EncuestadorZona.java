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
        //%s sustituye se sustituye por el string idZona
        //%d hace lo mismo con numeros enteros
        System.out.printf(">>Encuestador por zona %s comienza.\n", this.idZona);

        //Generamos numero aleatorio y lo guardamos
        Random r = new Random();
        int numRespuestas = 100 + r.nextInt(200 - 100) + 1;


        for (int i = 0; i < numRespuestas; i++) {
            //Genera aleatoriamente la respuesta entre el rango (0,9)
            int resp = r.nextInt(10);
            String respuesta = null;
            if (resp != 9) respuesta = "" + resp;
            if (resp == 9) respuesta = "NS/NC"; //No sabe o no contesta
            this.resultados.anotaRespuestas(this.idZona, respuesta);
        }
        //Ha terminado el encuestador
        System.out.printf("##Encuestador zona %s termina.\n", this.idZona);
    }
}