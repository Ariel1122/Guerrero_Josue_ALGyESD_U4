package Guerrero_Josue_ALGyESD_U4;

public class Ordenamientos {
    // ordena usando bubble sort
    public static void bubbleSort(int[] datos) {

        boolean intercambio;

        for (int i = 0; i < datos.length - 1; i++) {

            intercambio = false;

            for (int j = 0; j < datos.length - 1 - i; j++) {

                if (datos[j] > datos[j + 1]) {
                    int aux = datos[j];
                    datos[j] = datos[j + 1];
                    datos[j + 1] = aux;
                    intercambio = true;
                }
            }

            if (!intercambio) {
                break;
            }
        }
    }

    // ordena usando insertion sort
    public static void insertionSort(int[] datos) {

        for (int i = 1; i < datos.length; i++) {

            int actual = datos[i];
            int j = i - 1;

            while (j >= 0 && datos[j] > actual) {
                datos[j + 1] = datos[j];
                j--;
            }

            datos[j + 1] = actual;
        }
    }

    // inicia merge sort
    public static void mergeSort(int[] datos) {

        if (datos.length < 2) {
            return;
        }

        int[] auxiliar = new int[datos.length];
        mergeSortRecursivo(datos, auxiliar, 0, datos.length - 1);
    }

    // divide el arreglo en partes pequenas
    private static void mergeSortRecursivo(int[] datos, int[] auxiliar, int izquierda, int derecha) {

        if (izquierda >= derecha) {
            return;
        }

        int medio = izquierda + (derecha - izquierda) / 2;

        mergeSortRecursivo(datos, auxiliar, izquierda, medio);
        mergeSortRecursivo(datos, auxiliar, medio + 1, derecha);

        mezclar(datos, auxiliar, izquierda, medio, derecha);
    }

    // mezcla las partes ordenadas
    private static void mezclar(int[] datos, int[] auxiliar, int izquierda, int medio, int derecha) {

        for (int i = izquierda; i <= derecha; i++) {
            auxiliar[i] = datos[i];
        }

        int i = izquierda;
        int j = medio + 1;
        int k = izquierda;

        while (i <= medio && j <= derecha) {

            if (auxiliar[i] <= auxiliar[j]) {
                datos[k] = auxiliar[i];
                i++;
            } else {
                datos[k] = auxiliar[j];
                j++;
            }

            k++;
        }

        while (i <= medio) {
            datos[k] = auxiliar[i];
            i++;
            k++;
        }
    }

    // ordena usando shell sort
    public static void shellSort(int[] datos) {

        for (int salto = datos.length / 2; salto > 0; salto = salto / 2) {

            for (int i = salto; i < datos.length; i++) {

                int actual = datos[i];
                int j = i;

                while (j >= salto && datos[j - salto] > actual) {
                    datos[j] = datos[j - salto];
                    j = j - salto;
                }

                datos[j] = actual;
            }
        }
    }

    // ordena usando counting sort con numeros negativos
    public static void countingSort(int[] datos) {

        int minimo = datos[0];
        int maximo = datos[0];

        for (int numero : datos) {
            if (numero < minimo) {
                minimo = numero;
            }

            if (numero > maximo) {
                maximo = numero;
            }
        }

        int rango = maximo - minimo + 1;
        int[] conteo = new int[rango];

        for (int numero : datos) {
            conteo[numero - minimo]++;
        }

        int indice = 0;

        for (int i = 0; i < conteo.length; i++) {
            while (conteo[i] > 0) {
                datos[indice] = i + minimo;
                indice++;
                conteo[i]--;
            }
        }
    }

    // ordena usando radix sort con numeros negativos
    public static void radixSort(int[] datos) {

        int minimo = datos[0];

        for (int numero : datos) {
            if (numero < minimo) {
                minimo = numero;
            }
        }

        if (minimo < 0) {
            for (int i = 0; i < datos.length; i++) {
                datos[i] = datos[i] - minimo;
            }
        }

        radixSortPositivos(datos);

        if (minimo < 0) {
            for (int i = 0; i < datos.length; i++) {
                datos[i] = datos[i] + minimo;
            }
        }
    }

    // ordena numeros positivos por digitos
    private static void radixSortPositivos(int[] datos) {

        int maximo = datos[0];

        for (int numero : datos) {
            if (numero > maximo) {
                maximo = numero;
            }
        }

        for (int posicion = 1; maximo / posicion > 0; posicion = posicion * 10) {
            countingPorDigito(datos, posicion);
        }
    }

    // ordena segun el digito actual
    private static void countingPorDigito(int[] datos, int posicion) {

        int[] salida = new int[datos.length];
        int[] conteo = new int[10];

        for (int numero : datos) {
            int digito = (numero / posicion) % 10;
            conteo[digito]++;
        }

        for (int i = 1; i < conteo.length; i++) {
            conteo[i] = conteo[i] + conteo[i - 1];
        }

        for (int i = datos.length - 1; i >= 0; i--) {
            int digito = (datos[i] / posicion) % 10;
            salida[conteo[digito] - 1] = datos[i];
            conteo[digito]--;
        }

        for (int i = 0; i < datos.length; i++) {
            datos[i] = salida[i];
        }
    }
}