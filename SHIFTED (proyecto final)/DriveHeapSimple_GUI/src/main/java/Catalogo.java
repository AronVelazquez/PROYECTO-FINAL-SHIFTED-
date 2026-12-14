public class Catalogo {
    private Vehiculo[] autos = new Vehiculo[5];   
    private int cantidad = 0;                     

    public boolean agregarAuto(Vehiculo auto) {
        if (buscarPorId(auto.getId()) != null) {
            return false;
        }
        if (cantidad == autos.length) {
            crecer();
        }
        autos[cantidad] = auto;
        cantidad++;
        return true;
    }

    private void crecer() {
        Vehiculo[] nuevo = new Vehiculo[autos.length * 2];
        for (int i = 0; i < cantidad; i++) {
            nuevo[i] = autos[i];
        }
        autos = nuevo;
    }

    public Vehiculo buscarPorId(int id) {
        for (int i = 0; i < cantidad; i++) {
            if (autos[i].getId() == id) {
                return autos[i];
            }
        }
        return null;
    }

    public Vehiculo eliminarAuto(int id) {
        for (int i = 0; i < cantidad; i++) {
            if (autos[i].getId() == id) {
                Vehiculo quitado = autos[i];
                for (int j = i; j < cantidad - 1; j++) {
                    autos[j] = autos[j + 1];
                }
                autos[cantidad - 1] = null;   
                cantidad--;
                return quitado;
            }
        }
        return null;
    }

    public int getCantidad() { 
        return cantidad; 
    }

    public Vehiculo getAuto(int posicion) { 
        return autos[posicion]; 
    }

    public Vehiculo[] copiarAArreglo() {
        Vehiculo[] copia = new Vehiculo[cantidad];
        for (int i = 0; i < cantidad; i++) {
            copia[i] = autos[i];
        }
        return copia;
    }
}
