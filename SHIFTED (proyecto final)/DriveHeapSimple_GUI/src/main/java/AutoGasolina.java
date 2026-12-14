public class AutoGasolina extends Vehiculo {
    private double capacidadTanque; 

    public AutoGasolina(int id, String modelo, int anio, int kilometraje, double precio, double capacidadTanque) {
        super(id, modelo, anio, kilometraje, precio); 
        this.capacidadTanque = capacidadTanque;
    }

    public double getCapacidadTanque() { return capacidadTanque; }

    public String tipo() { return "Gasolina"; }
}
