package Guerrero_Josue_ALGyESD_U4;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    private static final int FILAS = 1000;
    private static final int COLUMNAS = 1000;
    private static final int MIN = -10000;
    private static final int MAX = 10000;
    private static final int MUESTRA_LENTA = 10000;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("analisis de complejidad algoritmica");

        // genera la matriz y la convierte en arreglo
        int[][] matriz = generarMatriz();
        int[] datos = matrizAArreglo(matriz);

        System.out.println("elementos generados: " + datos.length);

        System.out.print("ingrese el numero x: ");
        int x = scanner.nextInt();

        System.out.print("ingrese el valor objetivo: ");
        int objetivo = scanner.nextInt();

        // se ordena una copia para busqueda binaria e interpolacion
        int[] datosOrdenados = Arrays.copyOf(datos, datos.length);
        medirOrdenamiento("ordenamiento base con merge sort", datosOrdenados, "O(n log n)", "O(n)", 3);

        System.out.println("busquedas ");

        medirBusqueda("secuencial x", datos, x, 1);
        medirBusqueda("secuencial -x", datos, -x, 1);
        medirBusqueda("binaria x", datosOrdenados, x, 2);
        medirBusqueda("binaria -x", datosOrdenados, -x, 2);
        medirBusqueda("interpolacion x", datosOrdenados, x, 3);
        medirBusqueda("interpolacion -x", datosOrdenados, -x, 3);

        System.out.println("\n--- ordenamientos ---");

        int[] muestra = Arrays.copyOf(datos, MUESTRA_LENTA);

        medirOrdenamiento("bubble sort", Arrays.copyOf(muestra, muestra.length), "O(n^2)", "O(1)", 1);
        medirOrdenamiento("insertion sort", Arrays.copyOf(muestra, muestra.length), "O(n^2)", "O(1)", 2);
        medirOrdenamiento("merge sort", Arrays.copyOf(datos, datos.length), "O(n log n)", "O(n)", 3);
        medirOrdenamiento("shell sort", Arrays.copyOf(datos, datos.length), "depende de los saltos", "O(1)", 4);
        medirOrdenamiento("counting sort", Arrays.copyOf(datos, datos.length), "O(n + k)", "O(n + k)", 5);
        medirOrdenamiento("radix sort", Arrays.copyOf(datos, datos.length), "O(d * n)", "O(n + k)", 6);

        System.out.println("\n--- problema adicional ---");

        medirProblema("solucion generica", Arrays.copyOf(datos, MUESTRA_LENTA), objetivo, "O(n^2)", "O(1)", 1);
        medirProblema("solucion optimizada", datos, objetivo, "O(n)", "O(n)", 2);

        scanner.close();
    }

    // genera la matriz con numeros positivos y negativos
    private static int[][] generarMatriz() {

        Random random = new Random();
        int[][] matriz = new int[FILAS][COLUMNAS];

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                matriz[i][j] = random.nextInt(MAX - MIN + 1) + MIN;
            }
        }

        return matriz;
    }

    // convierte la matriz en arreglo
    private static int[] matrizAArreglo(int[][] matriz) {

        int[] arreglo = new int[FILAS * COLUMNAS];
        int indice = 0;

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                arreglo[indice] = matriz[i][j];
                indice++;
            }
        }

        return arreglo;
    }

    // mide una busqueda
    private static void medirBusqueda(String nombre, int[] datos, int valor, int tipo) {

        long inicio = System.nanoTime();
        Busquedas.ResultadoBusqueda resultado;

        if (tipo == 1) {
            resultado = Busquedas.secuencial(datos, valor);
        } else if (tipo == 2) {
            resultado = Busquedas.binaria(datos, valor);
        } else {
            resultado = Busquedas.interpolacion(datos, valor);
        }

        double tiempo = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.println("\n" + nombre);
        System.out.println("encontrado: " + resultado.encontrado);
        System.out.println("comparaciones: " + resultado.comparaciones);
        System.out.printf("tiempo: %.4f ms%n", tiempo);
    }

    // mide un ordenamiento
    private static void medirOrdenamiento(String nombre, int[] datos, String temporal, String espacial, int tipo) {

        long inicio = System.nanoTime();

        if (tipo == 1) {
            Ordenamientos.bubbleSort(datos);
        } else if (tipo == 2) {
            Ordenamientos.insertionSort(datos);
        } else if (tipo == 3) {
            Ordenamientos.mergeSort(datos);
        } else if (tipo == 4) {
            Ordenamientos.shellSort(datos);
        } else if (tipo == 5) {
            Ordenamientos.countingSort(datos);
        } else {
            Ordenamientos.radixSort(datos);
        }

        double tiempo = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.println("\n" + nombre);
        System.out.println("elementos: " + datos.length);
        System.out.printf("tiempo: %.4f ms%n", tiempo);
        System.out.println("temporal: " + temporal);
        System.out.println("espacial: " + espacial);
    }

    // mide el problema adicional
    private static void medirProblema(String nombre, int[] datos, int objetivo, String temporal, String espacial, int tipo) {

        long inicio = System.nanoTime();
        ProblemaSumaObjetivo.ResultadoSuma resultado;

        if (tipo == 1) {
            resultado = ProblemaSumaObjetivo.solucionGenerica(datos, objetivo);
        } else {
            resultado = ProblemaSumaObjetivo.solucionOptimizada(datos, objetivo);
        }

        double tiempo = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.println("\n" + nombre);
        System.out.println("elementos: " + datos.length);
        System.out.println("encontrado: " + resultado.encontrado);

        if (resultado.encontrado) {
            System.out.println("numero 1: " + resultado.numero1);
            System.out.println("numero 2: " + resultado.numero2);
            System.out.println("suma: " + (resultado.numero1 + resultado.numero2));
        }

        System.out.println("comparaciones: " + resultado.comparaciones);
        System.out.printf("tiempo: %.4f ms%n", tiempo);
        System.out.println("temporal: " + temporal);
        System.out.println("espacial: " + espacial);
    }
}