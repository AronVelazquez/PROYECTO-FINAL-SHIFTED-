public class Nodo<T> {
    private T dato;
    private Nodo<T> siguiente; //Apunta al sig nodo en la lista

    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null; //Inicializa como ult nodo de la lista
    }

    public T getDato() {
        return dato; 
    }

    public Nodo<T> getSiguiente() { 
        return siguiente; 
    }

    public void setSiguiente(Nodo<T> siguiente) { 
        this.siguiente = siguiente; 
    }

    public String direccion() {
        return "Nodo@" + Integer.toHexString(System.identityHashCode(this));
    }
}
