package gasolinerajava_refactorizada;

public class Combustible {
	private String nombre;
	private double PrecioLitroDiesel;
	private double PrecioLitroGasolina;
	private double stockDiesel;
	private double stockGasolina;
	private boolean puedeRepostarDiesel;
	private boolean puedeRepostarGasolina;
	private double PrecioDiesel;
	private double PrecioGasolina;

	public Combustible() {
		this.nombre = "";
		this.puedeRepostarDiesel = false;
		this.puedeRepostarGasolina = false;

	}

	public Combustible(String Nombre, double PrecioLitro) {
		this.nombre = Nombre;
		this.puedeRepostarDiesel = false;
		this.puedeRepostarGasolina = false;

	}

	public void tipoCombustible() {
		if (nombre.equals("Diesel")) {
			this.PrecioLitroDiesel = 1.60;
			this.stockDiesel = 50000;

		} else if (nombre.equals("Gasolina")) {
			this.PrecioLitroGasolina = 1.80;
			this.stockGasolina = 50000;
		} else {
			System.out.println("Cerrando el programa.....");
		}
	}

	public void comprobarRepostarDiesel(double CantidadLitro) {
		if (stockDiesel >= CantidadLitro) {
			stockDiesel -= CantidadLitro;
			puedeRepostarDiesel = true;
		} else {
			puedeRepostarDiesel = false;

		}
	}

	public void comprobarRepostarGasolina(double CantidadLitro) {
		if (stockGasolina >= CantidadLitro) {
			stockGasolina -= CantidadLitro;
			puedeRepostarGasolina = true;
		} else {
			puedeRepostarGasolina = false;

		}
	}

	public void repostarDiesel(double CantidadLitro) {
		if (puedeRepostarDiesel) {
			this.PrecioDiesel = CantidadLitro * PrecioLitroDiesel;
			System.out.println("Se ha introducido "+CantidadLitro+" Litros de Diesel");

		} else {
			System.out.println("No hay mucho stocks de ese combustible");
		}
	}

	public void repostarGasolina(double CantidadLitro) {
		if (puedeRepostarGasolina) {
			this.PrecioGasolina = CantidadLitro * PrecioLitroGasolina;
			System.out.println("Se ha introducido "+CantidadLitro+" Litros de Gasolina");

		} else {
			System.out.println("No hay mucho stocks de ese combustible");
		}
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPrecioLitroDiesel() {
		return "PrecioLitroDiesel: "+PrecioLitroDiesel+" €";
	}

	public void setPrecioLitroDiesel(double precioLitroDiesel) {
		PrecioLitroDiesel = precioLitroDiesel;
	}

	public String getPrecioLitroGasolina() {
		return "PrecioLitroGasolinera: "+PrecioLitroGasolina+" €";
	}

	public void setPrecioLitroGasolina(double precioLitroGasolinera) {
		PrecioLitroGasolina = precioLitroGasolinera;
	}

	public double getStockDiesel() {
		return stockDiesel;
	}

	public void setStockDiesel(double stockDiesel) {
		this.stockDiesel = stockDiesel;
	}

	public double getStockGasolina() {
		return stockGasolina;
	}

	public void setStockGasolina(double stockGasolina) {
		this.stockGasolina = stockGasolina;
	}

	public boolean isPuedeRepostarDiesel() {
		return puedeRepostarDiesel;
	}

	public void setPuedeRepostarDiesel(boolean puedeRepostarDiesel) {
		this.puedeRepostarDiesel = puedeRepostarDiesel;
	}

	public boolean isPuedeRepostarGasolina() {
		return puedeRepostarGasolina;
	}

	public void setPuedeRepostarGasolina(boolean puedeRepostarGasolina) {
		this.puedeRepostarGasolina = puedeRepostarGasolina;
	}

	public String getPrecioDiesel() {
		return "PrecioTotalDiesel: "+PrecioDiesel+" €";
	}

	public void setPrecioDiesel(double precioDiesel) {
		PrecioDiesel = precioDiesel;
	}

	public String getPrecioGasolina() {
		return "PrecioTotalGasolina: "+PrecioGasolina+" €";
	}

	public void setPrecioGasolina(double precioGasolina) {
		PrecioGasolina = precioGasolina;
	}

}
