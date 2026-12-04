package Gasolinera;

import java.util.Random;

public class SorteoGasolinera {
	private static int numeroObtenido;
	
	
	public SorteoGasolinera() {
		this.numeroObtenido = 0;
	}
	
	public static boolean participarSorteo(double totalLitros) {
        if (totalLitros >= 10.0) {
            Random random = new Random();
            numeroObtenido = random.nextInt(100) + 1; // Número entre 1 y 100
            System.out.println(numeroObtenido);
        }
        return false;
    }
	
	public void SorteoNumero() {
		Random random = new Random();
		int numeroSuerte = random.nextInt(100) + 1;
		
		if(numeroSuerte == numeroObtenido) {
			System.out.println("El numero que has obtenido es el premiado");
			System.out.println("El numero premiado era: "+numeroSuerte);
		}else {
			System.out.println("El numero que has obtenido no es el premiado");
			System.out.println("El numero premiado era: "+numeroSuerte);
		}
		
	}
}
