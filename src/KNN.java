import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KNN {
    
    private int k; // Número de vecinos a consultar
    private ArrayList<Instancia> memoriaEntrenamiento; // Lista de instancias de entrenamiento

    //Constructor para k
    public KNN(int k){
        //memoria vacia lista
        this.k = k;
        this.memoriaEntrenamiento = new ArrayList<>();
    }
    //Memorización de los datos en un arraylist
    public void entrenar(ArrayList<Instancia> conjuntoEntrenamiento){
        //limpia cualquier dato previo en memoria y luego agrega el nuevo conjunto de entrenamiento (memorización)
        this.memoriaEntrenamiento.clear();
        this.memoriaEntrenamiento.addAll(conjuntoEntrenamiento);
    }
    //Clasificación
    // RECIBE UN DATO NUEVO AUXILIAR para devolver el nombre de la clase que le corresponde 
    public String clasificar(Instancia aux){
        //Lista para guardar las distancias a todos los puntos de entrenamiento
        List<DistanciaClase> distancias = new ArrayList<>();//lista temporal para guardar que tan lejos está el dato nuevo de cada 
        //de los datos memorizados
        double[] vectorV = aux.getCaracteristicas(); //Extraemos el número de caracteristicas del dato nuevo para hacer las comparaciones

        // 1.- calcular la distancia de la nueva instancia contra todo el dataset guardado
        for (Instancia inst: memoriaEntrenamiento){
            double dist = calcularDistancia(vectorV, inst.getCaracteristicas()); //Llama al metodo para medir las similitudes
            distancias.add(new DistanciaClase(dist, inst.getClaseReal())); //guada de manera temporal en una lista el resultado
            // de la distancia y a que clase pertenece el dato memorizado.
        }
        // 2.- ordenar als distancias de menor a mayor
        Collections.sort(distancias); //de menor a mayor (todas las distancias, ordenadas "Los primeros elementos son los vecinos mas cercanos")


        //3.- Ptener los K vecinos más cercanos y contar las clases
        Map<String, Integer> conteoVotos = new HashMap<>(); //mapa de frecuencias para contar cuantos votos tiene cada clase
        for (int i = 0; i < k && i < distancias.size(); i++){ //revisamos en bucle solo para los primeros k vecinos
            String votoClase = distancias.get(i).getClase(); //se mira a que clase pertenece el vecino actual
            conteoVotos.put(votoClase, conteoVotos.getOrDefault(votoClase, 0) + 1); //suma un voto a la clase de la tabla de frecuencias.
        }
        //4.- Determinar la clase con más votos
        String claseGanadora = null; //quien tuvo más votos?
        int maxVotos = -1;
        for (Map.Entry<String, Integer> entry : conteoVotos.entrySet()){ //se revisa la tabla de frecuencias con los resultados de la votación
            if (entry.getValue() > maxVotos){ 
                maxVotos = entry.getValue();
                claseGanadora = entry.getKey();
                /*
                Si la clase actual tiene más votos
                que el score o record anterior, se convierte en la ganona
                 */
            }
        }
        return claseGanadora;
    }
    //CLASIFICACIÓN DEL CONJUNTO ENTERO (DE MANERA ITERATIVA)
    public void clasificarConjunto(ArrayList<Instancia> conjunto){
        for (int j = 0; j< conjunto.size(); j++){
            Instancia actual = conjunto.get(j);
            String claseCalculada = clasificar(actual);
            actual.setClaseResultante(claseCalculada);
        }
    }
    //Método auxiliar para calcular la distancia euclidiana entre dos vectores (N dimensiones)
    private double calcularDistancia(double[] p, double[] q){
        double suma = 0.0;
        //se asume que p y q tienen el mismo tamaño 
        for (int i = 0; i < p.length; i++){
            suma += Math.pow(p[i] - q[i], 2); //importante restar los valores de las mismas columas, se eleva al cuadrado y los va sumando
        }
        return Math.sqrt(suma);
    }
    //Clase Interna auxiliar
    /*
    Ayuda a que se vinculen la distancia con la clase y poder ordenar cada una fácilmente
    */
   private class DistanciaClase implements Comparable<DistanciaClase>{
        private double distancia;
        private String clase;

        public DistanciaClase(double distancia, String clase){
            this.distancia = distancia;
            this.clase = clase;
        }
        public String getClase() {
            return clase;
        }

        @Override
        public int compareTo(DistanciaClase other) {
            return Double.compare(this.distancia, other.distancia);
        }
    }
}
