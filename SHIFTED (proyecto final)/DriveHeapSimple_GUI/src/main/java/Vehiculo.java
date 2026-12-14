public abstract class Vehiculo {
    private int id;
    private int anio;
    private int kilometraje;
    private double precio;
    private boolean vendido;

    private String modelo;

    public Vehiculo(int id, String modelo, int anio, int kilometraje, double precio) {
        this.id = id;
        this.modelo = modelo;
        this.anio = anio;
        this.kilometraje = kilometraje;
        this.precio = precio;
        this.vendido = false;
    }

    public abstract String tipo();

    public String direccion() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(this));
    }

    public int getId() { return id; }
    public String getModelo() { return modelo; }
    public int getAnio() { return anio; }
    public int getKilometraje() { return kilometraje; }
    public double getPrecio() { return precio; }
    public boolean isVendido() { return vendido; }

    public void setPrecio(double precio) { this.precio = precio; }
    public void setVendido(boolean vendido) { this.vendido = vendido; }

    public String toString() {
        String texto = "#" + id + " Toyota " + modelo + " " + anio + " (" + tipo() + ") "
                + kilometraje + " km, $" + String.format("%,.0f", precio);
        if (vendido) {
            texto = texto + " [VENDIDO]";
        }
        return texto;
    }
}
