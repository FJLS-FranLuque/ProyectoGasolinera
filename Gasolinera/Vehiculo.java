package Gasolinera;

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

	    public void setMatricula(String matricula) {
			this.matricula = matricula;
		}
	   
		public void setModelo(String modelo) {
			this.modelo = modelo;
		}
		
	    public String getMatricula() { return matricula; }
	    public String getModelo() { return modelo; }
}
