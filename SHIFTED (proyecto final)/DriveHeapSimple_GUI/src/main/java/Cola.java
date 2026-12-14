public class Cola<T> {
    private Nodo<T> frente;   
    private Nodo<T> fin;     
    private int tamanio;

    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (fin == null) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
        tamanio++;
    }

    public T desencolar() {
        if (frente == null) {
            return null;
        }
        T dato = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) {
            fin = null;
        }
        tamanio--;
        return dato;
    }

    public boolean estaVacia() {
        return tamanio == 0; 
        }

    public int tamanio() { 
        return tamanio; 
    }

    public String comoTexto() {
        if (frente == null) {
            return "  (cola vacia)\n";
        }
        String texto = "";
        Nodo<T> actual = frente;
        int posicion = 1;
        while (actual != null) {
            texto = texto + "  " + posicion + ". " + actual.getDato() + "\n";
            actual = actual.getSiguiente();
            posicion++;
        }
        return texto;
    }
}
