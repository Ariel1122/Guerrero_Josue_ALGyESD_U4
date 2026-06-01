package Guerrero_Josue_ALGyESD_U4;

public class Busquedas {

    // realiza una busqueda secuencial
    public static ResultadoBusqueda secuencial(int[] datos, int valor) {

        long comparaciones = 0;

        for (int i = 0; i < datos.length; i++) {
            comparaciones++;

            if (datos[i] == valor) {
                return new ResultadoBusqueda(true, i, comparaciones);
            }
        }

        return new ResultadoBusqueda(false, -1, comparaciones);
    }

    // realiza una busqueda binaria en un arreglo ordenado
    public static ResultadoBusqueda binaria(int[] datos, int valor) {

        int izquierda = 0;
        int derecha = datos.length - 1;
        long comparaciones = 0;

        while (izquierda <= derecha) {

            int medio = izquierda + (derecha - izquierda) / 2;
            comparaciones++;

            if (datos[medio] == valor) {
                return new ResultadoBusqueda(true, medio, comparaciones);
            }

            if (datos[medio] < valor) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }

        return new ResultadoBusqueda(false, -1, comparaciones);
    }

    // realiza una busqueda por interpolacion en un arreglo ordenado
    public static ResultadoBusqueda interpolacion(int[] datos, int valor) {

        int izquierda = 0;
        int derecha = datos.length - 1;
        long comparaciones = 0;

        while (izquierda <= derecha && valor >= datos[izquierda] && valor <= datos[derecha]) {

            if (datos[izquierda] == datos[derecha]) {
                comparaciones++;

                if (datos[izquierda] == valor) {
                    return new ResultadoBusqueda(true, izquierda, comparaciones);
                }

                break;
            }

            int posicion = izquierda + (int) (((long) (valor - datos[izquierda])
                    * (derecha - izquierda)) / (datos[derecha] - datos[izquierda]));

            comparaciones++;

            if (datos[posicion] == valor) {
                return new ResultadoBusqueda(true, posicion, comparaciones);
            }

            if (datos[posicion] < valor) {
                izquierda = posicion + 1;
            } else {
                derecha = posicion - 1;
            }
        }

        return new ResultadoBusqueda(false, -1, comparaciones);
    }

    // guarda el resultado de una busqueda
    public static class ResultadoBusqueda {

        boolean encontrado;
        int indice;
        long comparaciones;

        public ResultadoBusqueda(boolean encontrado, int indice, long comparaciones) {
            this.encontrado = encontrado;
            this.indice = indice;
            this.comparaciones = comparaciones;
        }
    }
}