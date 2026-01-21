package lista;

//OPTIMIZADA PARA INSERCIONES Y ELIMINACIONES RAPIDAS O(1)
public class ListaEnlazadaSimple {

 private Nodo cabeza;
 
 public ListaEnlazadaSimple() {
     this.cabeza = null;
 }
 
 // METODO PARA INSERTAR UN NUEVO ELEMENTO AL FINAL DE LA LISTA
 // COMPLEJIDAD: O(N) PORQUE DEBE RECORRER HASTA EL FINAL
 public void insertar(int dato) {
     Nodo nuevoNodo = new Nodo(dato);
     
     // SI LA LISTA ESTA VACIA, EL NUEVO NODO ES LA CABEZA
     if (cabeza == null) {
         cabeza = nuevoNodo;
     } else {
         // RECORRER HASTA EL ULTIMO NODO
         Nodo actual = cabeza;
         while (actual.siguiente != null) {
             actual = actual.siguiente;
         }
         // ENLAZAR EL NUEVO NODO AL FINAL
         actual.siguiente = nuevoNodo;
     }
 }
 
 // METODO DE BUSQUEDA LINEAL EN LA LISTA ENLAZADA
 // COMPLEJIDAD: O(N) EN EL PEOR CASO
 // RETORNA TRUE SI ENCUENTRA EL ELEMENTO, FALSE EN CASO CONTRARIO
 public boolean busquedaLineal(int objetivo) {
     Nodo actual = cabeza;
     
     // RECORRER LA LISTA SECUENCIALMENTE
     while (actual != null) {
         // SI ENCUENTRA EL DATO, RETORNAR TRUE
         if (actual.dato == objetivo) {
             return true;
         }
         // AVANZAR AL SIGUIENTE NODO
         actual = actual.siguiente;
     }
     
     // SI RECORRIO TODA LA LISTA Y NO LO ENCONTRO, RETORNAR FALSE
     return false;
 }
 
 // METODO PARA MOSTRAR LOS ELEMENTOS DE LA LISTA
 public void mostrar() {
     Nodo actual = cabeza;
     System.out.print("Lista: ");
     while (actual != null) {
         System.out.print(actual.dato + " -> ");
         actual = actual.siguiente;
     }
     System.out.println("null");
 }
}