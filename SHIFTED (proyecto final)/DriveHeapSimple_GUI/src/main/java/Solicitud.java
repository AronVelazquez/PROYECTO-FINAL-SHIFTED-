public class Solicitud {
    private Usuario comprador;
    private Vehiculo vehiculo;

    public Solicitud(Usuario comprador, Vehiculo vehiculo) {
        this.comprador = comprador;
        this.vehiculo = vehiculo;
    }

    public Usuario getComprador() { 
        return comprador; 
    }
    
    public Vehiculo getVehiculo() { 
        return vehiculo; 
    }

    public String toString() {
        return comprador.getNombre() + " quiere el " + vehiculo.getModelo();
    }
}
