package vista;

import arreglo.ArregloBusquedaBinaria;
import lista.ListaEnlazadaSimple;


//MIDE LOS TIEMPOS DE EJECUCION Y PRESENTA LOS RESULTADOS
public class TestComparacionBusqueda {
 
 public static void main(String[] args) {
   
     System.out.println("=======================================================");
     System.out.println("  COMPARACION DE RENDIMIENTO: LISTA VS ARREGLO");
     System.out.println("=======================================================\n");
     
     // TAMAÑOS DE CONJUNTOS DE DATOS A PROBAR
     int[] tamanios = {1000, 5000, 10000, 50000, 100000};
     
     // ELEMENTO A BUSCAR (ULTIMO ELEMENTO PARA PEOR CASO)
     // EN BUSQUEDA LINEAL: PEOR CASO O(N)
     // EN BUSQUEDA BINARIA: AUN ASI ES O(LOG N)
     
     System.out.println("Tamaño\t\tEscenario A (ms)\tEscenario B (ms)");
     System.out.println("      \t\tLista + Lineal\t\tArreglo + Binaria");
     System.out.println("-------------------------------------------------------");
     
     // PROBAR CON CADA TAMAÑO
     for (int tamanio : tamanios) {
         // ELEMENTO A BUSCAR: EL ULTIMO PARA SIMULAR PEOR CASO
         int objetivo = (tamanio - 1) * 2;
         
         // ESCENARIO A: LISTA ENLAZADA CON BUSQUEDA LINEAL
         ListaEnlazadaSimple lista = new ListaEnlazadaSimple();
         
         // LLENAR LA LISTA CON DATOS
         for (int i = 0; i < tamanio; i++) {
             lista.insertar(i * 2);
         }
         
         // MEDIR TIEMPO DE BUSQUEDA EN LISTA ENLAZADA
         long inicioLista = System.nanoTime();
         boolean resultadoLista = lista.busquedaLineal(objetivo);
         long finLista = System.nanoTime();
         
         // CALCULAR TIEMPO EN MILISEGUNDOS
         double tiempoLista = (finLista - inicioLista) / 1_000_000.0;
         
         // ESCENARIO B: ARREGLO CON BUSQUEDA BINARIA
         int[] arreglo = ArregloBusquedaBinaria.crearArregloOrdenado(tamanio);
         
         // MEDIR TIEMPO DE BUSQUEDA EN ARREGLO
         long inicioArreglo = System.nanoTime();
         boolean resultadoArreglo = ArregloBusquedaBinaria.buscar(arreglo, objetivo);
         long finArreglo = System.nanoTime();
         
         // CALCULAR TIEMPO EN MILISEGUNDOS
         double tiempoArreglo = (finArreglo - inicioArreglo) / 1_000_000.0;
         
         // MOSTRAR RESULTADOS EN FORMATO TABLA
         System.out.printf("%d\t\t%.6f\t\t%.6f\n", tamanio, tiempoLista, tiempoArreglo);
     }
     
     System.out.println("=======================================================");
     System.out.println("\nPRUEBAS COMPLETADAS EXITOSAMENTE");
     System.out.println("Analice los resultados para comprender los trade-offs");
     System.out.println("=======================================================");
 }
}