
import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
import java.util.ArrayList;

public class Tokenizador {
    
    public static ArrayList<Instancia> lecturaCSV(String ruta){
        ArrayList<Instancia> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            //Linea para leer todas las instancias una a una
            String linea;
            //mientras que en la lectura de una linea no sea nula, se va a procesar
            while((linea = br.readLine()) != null){
                if (linea.trim().isEmpty()) continue; // Saltar líneas vacías si es que existen
                //se mocha la linea por partes en comas para obtener todas las caracteritcias
                String[] partes = linea.split(",");
                //contamos el numero de columnas que hay por filas en cada parte para saber cuantas caracteristicas hay y cual es la clase
                int totalColumnas = partes.length;

                // Para filas sin al menos 1 caracteristica y 1 clase, se omiten
                if (totalColumnas < 2) continue;
                //valor del numero de caracteristicas es el total de columnas menos 1, porque la ultima columna es la clase
                int numCaracteristicas = totalColumnas - 1;
                //arreglo para cada caracteristica de la instancia, se inicializa con el numero de caracteristicas que se obtuvo
                double[] caracteristicas = new double[numCaracteristicas];
                try{
                    //lectura de todas las columnas 
                    for (int i = 0; i < numCaracteristicas; i++){
                        caracteristicas[i] = Double.parseDouble(partes[i].trim());
                    }
                    // La última columna siempre es la clase
                    String claseReal = partes[totalColumnas-1].trim();
                    lista.add(new Instancia(claseReal, caracteristicas));
                } catch(NumberFormatException e){
                    System.err.println("Error al convertir a número en la línea: " + linea);
                    // Omitir esta línea y continuar con la siguiente
                }
            }
    } catch( IOException e){
        System.err.println("Error al leer el archivo: " + e.getMessage());
    }
    return lista;
}
}