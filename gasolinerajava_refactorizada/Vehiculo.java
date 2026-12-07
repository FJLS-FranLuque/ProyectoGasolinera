package gasolinerajava_refactorizada;

public class Vehiculo {
    private String matricula;
    private String modelo;

    public Vehiculo() {
        this.matricula = "";
        this.modelo = "";
    }

    public Vehiculo(String matricula, String modelo) {
        this.matricula = matricula;
        this.modelo = modelo;
    }

    // Constructor copia
    public Vehiculo(Vehiculo v) {
        this.matricula = v.getMatricula();
        this.modelo = v.getModelo();
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public String getModelo() {
        return this.modelo;
    }

    public String toString() {
        return "Vehiculo [matricula=" + this.matricula + ", modelo=" + this.modelo + "]";
    }
}