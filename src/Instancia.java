public class Instancia {
    private String claseReal; // La clase original del dataset
    private String claseResultante; // La clase que asignará tu modelo
    private double[] caracteristicas;

    // Constructor para inicializar vacío
    public Instancia(int n) {
        caracteristicas = new double[n];
    }

    // Constructor con datos
    public Instancia(String claseReal, double[] aux) {
        this.claseReal = claseReal;
        // Se clona el arreglo para evitar referencias compartidas
        this.caracteristicas = aux.clone(); 
    }

    // --- Métodos de Encapsulamiento (Getters y Setters) ---
    
    public String getClaseReal() {
        return claseReal;
    }

    public void setClaseReal(String claseReal) {
        this.claseReal = claseReal;
    }

    public String getClaseResultante() {
        return claseResultante;
    }

    public void setClaseResultante(String claseResultante) {
        this.claseResultante = claseResultante;
    }

    public double[] getCaracteristicas() {
        return caracteristicas;
    }
}