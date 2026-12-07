package gasolinerajava_refactorizada;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Comida {
	BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	private String producto;
	private double precio;
	private int stock;
	private double precioTotal;

	public Comida() {
		this.producto = "";
		this.precio = 0;
		this.stock = 0;
		this.precioTotal = 0;

	}

	public Comida(String producto, double precio, int stock) {
		this.producto = producto;
		this.precio = precio;
		this.stock = stock;
	}

	public Boolean comprobarQuiereComida(Boolean quiereComida) {
		if (quiereComida) {
			System.out.println("¿Que quiere comprar?");
			System.out.println(
					"Comida: \n1.PatatasFritas \n2.Bocadillos \n3.Hamburguesas \n4.Hot Dog \n5.Pizza \n6.Chocolates\nRefrescos: \n1.Agua \n2.Refresco \n3.BebidasEnergeticas");
		}else if(!quiereComida) {
			System.out.println("No has comprada nada");
		}
		return quiereComida;
	}

	public void preciosComidas(Boolean comprarMas, int quiereMas, String tipoComida) throws NumberFormatException, IOException {
		do {
			if (tipoComida.equals("PatatasFritas")) {
				precio = 2;
				stock = 100;
				stock--;
				precioTotal += precio;
			} else if (tipoComida.equals("Refresco")) {
				precio = 2.5;
				stock = 100;
				stock--;
				precioTotal += precio;
			} else if (tipoComida.equals("Agua")) {
				precio = 2;
				stock = 100;
				stock--;
				precioTotal += precio;
			} else if (tipoComida.equals("Chocolates")) {
				precio = 2;
				stock = 100;
				stock--;
				precioTotal += precio;
			} else if (tipoComida.equals("Bocadillos")) {
				precio = 5;
				stock = 100;
				stock--;
				precioTotal += precio;
			} else if (tipoComida.equals("Hamburguesas")) {
				precio = 5;
				stock = 100;
				stock--;
				precioTotal += precio;
			} else if (tipoComida.equals("Hot Dog")) {
				precio = 4;
				stock = 100;
				stock--;
				precioTotal += precio;
			} else if (tipoComida.equals("Pizza")) {
				precio = 10;
				stock = 100;
				stock--;
				precioTotal += precio;
			} else if (tipoComida.equals("BebidasEnergeticas")) {
				precio = 3;
				stock = 100;
				stock--;
				precioTotal += precio;
			}

			System.out.println("¿Te gustaria comprar alguna otra cosa?(1 = SI y 2 = NO)");
			quiereMas = Integer.parseInt(entrada.readLine());

			if (quiereMas == 1) {
				comprarMas = true;
			} else if (quiereMas == 2) {
				comprarMas = false;
			}
			
			if(comprarMas) {
			System.out.println("¿Que quiere comprar?");
			System.out.println(
					"Comida: \n1.PatatasFritas \n2.Bocadillos \n3.Hamburguesas \n4.Hot Dog \n5.Pizza \n6.Chocolates");
			System.out.println("Refrescos: \n1.Agua \n2.Refresco \n3.BebidasEnergetica");
			
			}
			
			if(comprarMas) {
				tipoComida = entrada.readLine();
			}
			
		} while (comprarMas);

	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public String getPrecioTotal() {
		return "El Precio Total es: " + precioTotal + " €";
	}

	public void setPrecioTotal(double precioTotal) {
		this.precioTotal = precioTotal;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public boolean vender(int cantidad) {
		if (stock >= cantidad) {
			stock -= cantidad;
			return true;
		}
		return false;
	}

	public String getProducto() {
		return producto;
	}

	public double getPrecio() {
		return precio;
	}
}
