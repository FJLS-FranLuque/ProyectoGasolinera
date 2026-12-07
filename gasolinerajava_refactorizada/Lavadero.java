package gasolinerajava_refactorizada;

public class Lavadero {
    private final static double PRECIO_BASICO = 2.0;
    private final static double PRECIO_PLUS = 5.0;
    private final static double PRECIO_PREMIUM = 10.0;

    private String tipoPrograma;
    private double precio;

    public Lavadero() {
        this.tipoPrograma = "";
        this.precio = 0;
    }

    public Lavadero(String tipoPrograma, double precio) {
        this.tipoPrograma = tipoPrograma;
        this.precio = precio;
    }

    // Constructor copia
    public Lavadero(Lavadero l) {
        this.tipoPrograma = l.getTipoPrograma();
        this.precio = l.precio;
    }

    public String calcularPrecioLavadero(String tipoPrograma) {
        this.tipoPrograma = tipoPrograma;

        if (tipoPrograma.equalsIgnoreCase("Basico")) {
            this.precio = PRECIO_BASICO;
        } else if (tipoPrograma.equalsIgnoreCase("Plus")) {
            this.precio = PRECIO_PLUS;
        } else if (tipoPrograma.equalsIgnoreCase("Premium")) {
            this.precio = PRECIO_PREMIUM;
        } else {
            this.precio = 0;
        }

        return this.getPrecio();
    }

    public String getTipoPrograma() {
        return this.tipoPrograma;
    }

    public void setTipoPrograma(String tipoPrograma) {
        this.tipoPrograma = tipoPrograma;
    }

    public String getPrecio() {
        return "Precio Lavado Seleccionado es: " + this.precio + " €";
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}