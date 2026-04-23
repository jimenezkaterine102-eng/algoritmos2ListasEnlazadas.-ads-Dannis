public class Main{
    public static void main (String[] args){
        ListaEnlazada historial = new ListaEnlazada();
        //agrego 5 cancions al historial
        historial.insertarAlFinal("Cancion 1 - Vallenato");
        historial.insertarAlFinal("Cancion 2 - Romanticas");
        historial.insertarAlFinal("Cancion 3 - Reggaeton");
        historial.insertarAlFinal("Cancion 4 - Salsa");
        historial.insertarAlFinal("Cancion 5 - Merengue");

        System.out.println("Historial inicial");
        historial.mostrar();

        //Prar elminiar la primera cancion que se reproduce
        String eliminada = historial.eliminarAlInicio();
        System.out.println("\nSe elimino la primera cancion reproducida: " + eliminada);

        //Para buscar canciones especificas que esten registradas
        String buscada = "cancion 3 - reggaeton";
        boolean encontrada = historial.buscar(buscada);
        System.out.println("\n¿Esta '" + buscada + "' en el historial? " + encontrada);

        //Para mostar la lista actualizada
        System.out.println("\nHistrorial actualizado");
        historial.mostrar();
        
        
    }
}