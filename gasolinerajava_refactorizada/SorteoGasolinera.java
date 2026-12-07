package gasolinerajava_refactorizada;

public class SorteoGasolinera {
    // Constantes en mayúsculas para evitar números mágicos
    private final static double LITROS_MINIMOS = 10.0;
    private final static int NUMERO_MAXIMO = 100;

    private static int numeroObtenido;

    public SorteoGasolinera() {
        numeroObtenido = 0;
    }

    public static boolean participarSorteo(double totalLitros) {
        if (totalLitros >= LITROS_MINIMOS) {
            numeroObtenido = ((int) Math.floor(Math.random() * NUMERO_MAXIMO)) + 1; // Número entre 1 y 100
            System.out.println(numeroObtenido);
            return true;
        }
        return false;
    }

    public void SorteoNumero() {
        int numeroSuerte = ((int) Math.floor(Math.random() * NUMERO_MAXIMO)) + 1;

        if (numeroSuerte == numeroObtenido) {
            System.out.println("El numero que has obtenido es el premiado");
        } else {
            System.out.println("El numero que has obtenido no es el premiado");
        }
        System.out.println("El numero premiado era: " + numeroSuerte);
    }
}