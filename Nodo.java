public class Nodo {
    String dato;       // El pasajero (dato almacenado)
    Nodo siguiente;    // El gancho que conecta al próximo vagón

    public Nodo(String dato) {
        this.dato = dato;
        this.siguiente = null; // Aún no hay vagón siguiente
    }
}
