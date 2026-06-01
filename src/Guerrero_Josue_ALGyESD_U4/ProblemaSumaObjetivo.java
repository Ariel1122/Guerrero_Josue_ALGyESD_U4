package Guerrero_Josue_ALGyESD_U4;

import java.util.HashMap;


public class ProblemaSumaObjetivo {

    // solucion generica con dos bucles anidados
    public static ResultadoSuma solucionGenerica(int[] datos, int objetivo) {

        long comparaciones = 0;

        for (int i = 0; i < datos.length; i++) {
            for (int j = i + 1; j < datos.length; j++) {

                comparaciones++;

                if (datos[i] + datos[j] == objetivo) {
                    return new ResultadoSuma(true, datos[i], datos[j], comparaciones);
                }
            }
        }

        return new ResultadoSuma(false, 0, 0, comparaciones);
    }

    // solucion optimizada usando hashmap
    public static ResultadoSuma solucionOptimizada(int[] datos, int objetivo) {

        HashMap<Integer, Integer> vistos = new HashMap<>();
        long comparaciones = 0;

        for (int numeroActual : datos) {

            int complemento = objetivo - numeroActual;
            comparaciones++;

            if (vistos.containsKey(complemento)) {
                return new ResultadoSuma(true, complemento, numeroActual, comparaciones);
            }

            vistos.put(numeroActual, numeroActual);
        }

        return new ResultadoSuma(false, 0, 0, comparaciones);
    }

    // guarda el resultado de la suma objetivo
    public static class ResultadoSuma {

        boolean encontrado;
        int numero1;
        int numero2;
        long comparaciones;

        public ResultadoSuma(boolean encontrado, int numero1, int numero2, long comparaciones) {
            this.encontrado = encontrado;
            this.numero1 = numero1;
            this.numero2 = numero2;
            this.comparaciones = comparaciones;
        }
    }
}