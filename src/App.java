import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        
        //metodo general para las instancias de x csv
        ArrayList<Instancia> dataset = Tokenizador.lecturaCSV("c:\\Users\\shino\\Documents\\6to Semestre\\Machine Learning\\iris\\iris.csv");

        if (dataset.isEmpty()) {
            System.out.println("No se pudieron cargar los datos. Verifique la ruta del archivo.");
            return;
        }
        //Inicializamos KNN con 3
        int k = 3;
        KNN modeloKnn = new KNN(k);
        System.out.println("Memorizando pai: " + dataset.size() + " instancias...");
        modeloKnn.entrenar(dataset);

        System.out.println("Clasificando con K = "+ k + "..." );
        modeloKnn.clasificarConjunto(dataset);
        evaluarModelo(dataset);
    }
        //mismo método evaluarmodelo()
        public static void evaluarModelo(ArrayList<Instancia> conjunto) {
        int aciertos = 0;
        
        System.out.println("\n--- RESULTADOS ---");
        for (int i = 0; i < conjunto.size(); i++) {
            Instancia inst = conjunto.get(i);
            
            // Comparamos la clase original con la que calculó tu algoritmo
            if (inst.getClaseReal().equals(inst.getClaseResultante())) {
                aciertos++;
            }
            
            // Imprimimos solo las primeras 5 y las últimas 5 para no saturar la consola
            if (i < 5 || i > conjunto.size() - 6) {
                System.out.println("Real: " + inst.getClaseReal() + " | Modelo dijo: " + inst.getClaseResultante());
            }
            if (i == 5) {
                System.out.println("... [omitiendo resultados intermedios] ...");
            }
        }

        double precision = ((double) aciertos / conjunto.size()) * 100;
        System.out.println("\nTotal de instancias: " + conjunto.size());
        System.out.println("Aciertos: " + aciertos);
        System.out.println("Precisión Global: **" + String.format("%.2f", precision) + "%**");
    
    }
}
