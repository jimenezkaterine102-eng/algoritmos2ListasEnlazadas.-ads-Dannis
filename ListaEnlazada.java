public class ListaEnlazada {
    private Nodo cabeza;   // El primer vagón del tren
    private int tamanio;

    public ListaEnlazada() {
        this.cabeza = null; // Tren vacío
        this.tamanio = 0;
    }

    // Insertar al inicio – O(1)
    public void insertarAlInicio(String dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cabeza; // El nuevo vagón se conecta al antiguo primero
        cabeza = nuevo;           // Ahora el nuevo es el primero
        tamanio++;
    }

    // Insertar al final – O(n)
    public void insertarAlFinal(String dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) { cabeza = nuevo; tamanio++; return; }
        Nodo actual = cabeza;
        while (actual.siguiente != null)  // Recorre hasta el último
            actual = actual.siguiente;
        actual.siguiente = nuevo; // El último vagón engancha al nuevo
        tamanio++;
    }

    // Eliminar al inicio – O(1)
    public String eliminarAlInicio() {
        if (cabeza == null) return null;
        String dato = cabeza.dato;
        cabeza = cabeza.siguiente; // El segundo vagón pasa a ser el primero
        tamanio--;
        return dato;
    }

    // Buscar un elemento – O(n)
    public boolean buscar(String dato) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato)) return true;
            actual = actual.siguiente;
        }
        return false;
    }

    // Mostrar todos los elementos
    public void mostrar() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }
    
    //Implementa el método 'tamanio()' que retorne cuántos elementos tiene la lista.
    public int tamanio(){
        return tamanio;
    }

    //Crear 'obtenerPorIndice(int i)' que retorne el elemento en la posición i.
    public String obtenerPorIndice(int i){
        if (i < 0 || i >= tamanio) throw new IndexOutOfBoundsException("indice invalido");
        Nodo actual = cabeza;
        for (int pos = 0; pos < i; pos++){
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    //Implementa 'eliminarPorValor(String dato)' que elimine el primer nodo que contenga ese valor.
    public boolean eliminarPorValor(String dato){
        if (cabeza == null) return false;
        if (cabeza.dato.equals(dato)){
            cabeza = cabeza.siguiente;
            tamanio--;
            return true;
        }
        Nodo actual = cabeza;
        while (actual.siguiente != null){
            if (actual.siguiente.dato.equals(dato)){
                actual.siguiente = actual.siguiente.siguiente;
                tamanio--;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    //Agrega 'invertir()' que invierta el orden de la lista (sin usar estructuras auxiliares)
    public void invertir(){
    Nodo anterior = null;
    Nodo actual = cabeza;
    Nodo siguiente;
    while (actual != null){
        siguiente = actual.siguiente;
        actual.siguiente = anterior;
        anterior = actual;
        actual = siguiente;  
      }
      cabeza = anterior;
    }
}
