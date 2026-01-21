package arreglo;

public class ArregloBusquedaBinaria {

    // CREA Y LLENA UN ARREGLO ORDENADO DE TAMANIO DADO
    // LOS DATOS SE GENERAN DE FORMA ASCENDENTE
    public static int[] crearArregloOrdenado(int tamanio) {
        int[] arreglo = new int[tamanio];

        // SE LLENA EL ARREGLO CON VALORES ORDENADOS
        for (int i = 0; i < tamanio; i++) {
            arreglo[i] = i * 2;
        }

        return arreglo;
    }

    // METODO DE BUSQUEDA BINARIA RECURSIVA
    // COMPLEJIDAD TEMPORAL O(LOG N)
    public static boolean busquedaBinaria(int[] arreglo, int objetivo, int inicio, int fin) {

        // SI EL RANGO DE BUSQUEDA ES INVALIDO, EL ELEMENTO NO EXISTE
        if (inicio > fin) {
            return false;
        }

        // CALCULA LA POSICION MEDIA DEL RANGO ACTUAL
        int medio = inicio + (fin - inicio) / 2;

        // COMPARA EL VALOR CENTRAL CON EL OBJETIVO
        if (arreglo[medio] == objetivo) {
            return true;
        }

        // SI EL OBJETIVO ES MENOR, BUSCA EN LA MITAD IZQUIERDA
        if (objetivo < arreglo[medio]) {
            return busquedaBinaria(arreglo, objetivo, inicio, medio - 1);
        }

        // SI EL OBJETIVO ES MAYOR, BUSCA EN LA MITAD DERECHA
        return busquedaBinaria(arreglo, objetivo, medio + 1, fin);
    }

    // METODO AUXILIAR QUE INICIA LA BUSQUEDA BINARIA
    // EVITA QUE EL USUARIO MANEJE LOS INDICES
    public static boolean buscar(int[] arreglo, int objetivo) {
        return busquedaBinaria(arreglo, objetivo, 0, arreglo.length - 1);
    }
}
