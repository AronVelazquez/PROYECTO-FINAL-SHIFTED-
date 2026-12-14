public class Busquedas {
    public static int comparaciones = 0;

    public static int lineal(Vehiculo[] arreglo, int id) {
        comparaciones = 0;
        for (int i = 0; i < arreglo.length; i++) {
            comparaciones++;
            if (arreglo[i].getId() == id) {
                return i;
            }
        }
        return -1;   //no encontrado
    }

    public static int binaria(Vehiculo[] arreglo, int id) {
        comparaciones = 0;
        int bajo = 0;
        int alto = arreglo.length - 1;
        while (bajo <= alto) {
            int medio = (bajo + alto) / 2;
            comparaciones++;
            if (arreglo[medio].getId() == id) {
                return medio;
            } else if (arreglo[medio].getId() < id) {
                bajo = medio + 1;    
            } else {
                alto = medio - 1;    
            }
        }
        return -1; // no encontrado
    }
}
