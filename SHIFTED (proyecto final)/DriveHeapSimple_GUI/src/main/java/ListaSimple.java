public class ListaSimple<T> {
    private Nodo<T> cabeza;   
    private int tamanio;

    public ListaSimple() {
        cabeza = null;
        tamanio = 0;
    }

    public void agregarAlFinal(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        tamanio++;
    }

    public T obtener(int indice) {
        if (indice < 0 || indice >= tamanio) {
            return null;
        }
        Nodo<T> actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getDato();
    }

    public boolean contiene(T dato) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.getDato() == dato) {
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    public boolean eliminar(T dato) {
        Nodo<T> anterior = null;
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.getDato() == dato) {
                if (anterior == null) { //Si era 1er nodo (cabeza)
                    cabeza = actual.getSiguiente();      
                } else {
                    anterior.setSiguiente(actual.getSiguiente());
                }
                tamanio--;
                return true;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        }
        return false;
    }

    public int tamanio() { return tamanio; }

    public String depurar() {
        if (cabeza == null) {
            return "  (lista vacia)\n";
        }
        String texto = "";
        Nodo<T> actual = cabeza;
        while (actual != null) {
            String siguiente = "null";
            if (actual.getSiguiente() != null) {
                siguiente = actual.getSiguiente().direccion();
            }
            texto = texto + "  " + actual.direccion() + " | siguiente=" + siguiente
                    + " | dato en @" + Integer.toHexString(System.identityHashCode(actual.getDato()))
                    + " = " + actual.getDato() + "\n";
            actual = actual.getSiguiente();
        }
        return texto;
    }
}
