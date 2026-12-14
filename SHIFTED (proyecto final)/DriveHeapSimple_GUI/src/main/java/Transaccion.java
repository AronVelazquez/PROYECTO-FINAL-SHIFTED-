public class Transaccion {
    private int profundidad = 0;                       // cuantos metodos estan apilados
    private StringBuilder registro = new StringBuilder();

    public String getRegistro() {
        return registro.toString();
    }

    public boolean comprarVehiculo(Usuario comprador, Vehiculo vehiculo) {
        registro = new StringBuilder();    // registro nuevo
        profundidad = 0;
        entrar("comprarVehiculo(" + comprador.getNombre() + ", " + vehiculo.getModelo() + ")");
        boolean exito = false;
        if (vehiculo.isVendido()) {
            mensaje("El vehiculo ya fue vendido");
        } else if (validarCredito(comprador, vehiculo)) {
            exito = transferirPropiedad(comprador, vehiculo);
        }
        salir("comprarVehiculo()");
        return exito;
    }

    private boolean validarCredito(Usuario comprador, Vehiculo vehiculo) {
        entrar("validarCredito()");
        boolean aprobado = comprador.getCredito() >= vehiculo.getPrecio();
        if (aprobado) {
            mensaje("Credito aprobado");
        } else {
            mensaje("Credito insuficiente");
        }
        salir("validarCredito()");
        return aprobado;
    }

    private boolean transferirPropiedad(Usuario comprador, Vehiculo vehiculo) {
        entrar("transferirPropiedad()");
        vehiculo.setVendido(true);                                   // cambia el objeto compartido
        comprador.getPropios().agregarAlFinal(vehiculo);             // guarda otra REFERENCIA al mismo objeto
        comprador.setCredito(comprador.getCredito() - vehiculo.getPrecio());
        mensaje("Propiedad transferida. Credito restante: $" + String.format("%,.0f", comprador.getCredito()));
        salir("transferirPropiedad()");
        return true;
    }

    private void entrar(String metodo) {
        profundidad++;
        registro.append(sangria() + "-> entra " + metodo + "   [marcos en pila: " + profundidad + "]\n");
    }

    private void salir(String metodo) {
        registro.append(sangria() + "<- sale  " + metodo + "\n");
        profundidad--;
    }

    private void mensaje(String texto) {
        registro.append(sangria() + "   " + texto + "\n");
    }

    private String sangria() {
        String espacios = "";
        for (int i = 1; i < profundidad; i++) {
            espacios = espacios + "  ";
        }
        return espacios;
    }
}
