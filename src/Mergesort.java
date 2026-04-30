public class Mergesort {
    public void merge(int arr[], int l, int m, int r) { // Metodo que combina dos subarreglos de arr[]
        int n1 = m - l + 1; // Calcula el tamaño del subarreglo izquierdo
        int n2 = r - m;     // Calcula el tamaño del subarreglo derecho

        int L[] = new int[n1]; // Crea un arreglo temporal para el primer subarreglo
        int R[] = new int[n2]; // Crea un arreglo temporal para el segundo subarreglo

        // Copia los elementos del primer subarreglo en L[]
        for (int i = 0; i < n1; ++i)
            L[i] = arr[l + i]; // Copia cada elemento de arr[] a L[]

        // Copia los elementos del segundo subarreglo en R[]
        for (int j = 0; j < n2; ++j)
            R[j] = arr[m + 1 + j]; // Copia cada elemento de arr[] a R[]

        int i = 0, j = 0; // Inicializa los índices i y j para recorrer L[] y R[]
        int k = l;        // Inicializa el índice k para el arreglo original arr[]

        // Compara los elementos de L[] y R[] y los coloca en orden en arr[]
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) { // Si el elemento de L es menor o igual al de R
                arr[k] = L[i];  // Coloca L[i] en arr[k]
                i++;            // Incrementa índice de L[]
            } else {
                arr[k] = R[j];  // Coloca R[j] en arr[k] si R[j] es menor
                j++;            // Incrementa índice de R[]
            }
            k++; // Incrementa índice de arr[]
        }

        // Copia los elementos restantes de L[], si los hay
        while (i < n1) {
            arr[k] = L[i]; // Coloca el elemento de L en arr
            i++;           // Incrementa índice de L[]
            k++;           // Incrementa índice de arr[]
        }

        // Copia los elementos restantes de R[], si los hay
        while (j < n2) {
            arr[k] = R[j]; // Coloca el elemento de R en arr
            j++;           // Incrementa índice de R[]
            k++;           // Incrementa índice de arr[]
        }
    }

    public void sort(int arr[], int l, int r) { // Metodo recursivo que divide el arreglo
        if (l < r) { // Si el índice izquierdo es menor que el derecho
            int m = l + (r - l) / 2; // Calcula el índice medio para dividir el arreglo

            sort(arr, l, m);     // Ordena la primera mitad
            sort(arr, m + 1, r); // Ordena la segunda mitad

            merge(arr, l, m, r); // Combina las dos mitades ordenadas
        }
    }

}