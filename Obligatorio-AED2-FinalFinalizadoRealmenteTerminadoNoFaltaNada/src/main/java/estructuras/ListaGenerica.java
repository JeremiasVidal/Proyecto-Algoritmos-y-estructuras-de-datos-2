package estructuras;

import interfaz.DarValor;

public class ListaGenerica<T> {

    private int largo;

    private class NodoLista {
        private T dato;
        private NodoLista sig;


        public NodoLista(T dato) {
            this.dato = dato;
        }

        public NodoLista(T dato, NodoLista sig) {
            this.dato = dato;
            this.sig = sig;
        }
    }

    private NodoLista inicio;
    private NodoLista ultimo;

    public void agregarInicio(T dato) {
        this.inicio = new NodoLista(dato, inicio);
        if (ultimo == null) {
            ultimo = inicio;
        }
        this.largo++;
    }

    public void agregarUltimo(T dato) {
        if (ultimo == null) {
            agregarInicio(dato);
        } else {
            NodoLista nuevoUlti = new NodoLista(dato);
            this.ultimo.sig = nuevoUlti;
            this.ultimo = nuevoUlti;
            this.largo++;
        }
    }

    public boolean esVacia() {
        return inicio == null;
    }

    public T removerInicio() {
        if (!esVacia()) {
            T resultado = inicio.dato;
            if (inicio == ultimo) {
                inicio = null;
                ultimo = null;
            } else {
                inicio = inicio.sig;
            }
            this.largo--;
            return resultado;
        } else {
            return null;
        }
    }

    public String imprimir() {
        return imprimir("", inicio);
    }

    private String imprimir(String envi, NodoLista actual) {
        if (actual == null) {
            return "";
        } else {
            envi += actual.dato.toString() + "|" + imprimir(envi, actual.sig);
        }
        return envi;
    }

    public T buscar(String daBusc) {
        return buscar(daBusc, inicio);
    }

    private T buscar(String daBusc, NodoLista nodoActual) {
        if (nodoActual == null) {
            return null;
        } else {
            if (nodoActual.equals(daBusc)) {
                return nodoActual.dato;
            } else {
                return buscar(daBusc, nodoActual.sig);
            }
        }
    }

    public int getLargo() {
        return largo;
    }

    public T getPorIndice(int indice) {
        NodoLista nodoActual = inicio;
        if (nodoActual != null) {
            for (int i = 0; i < largo; i++) {
                if (i == indice) {
                    return nodoActual.dato;
                }
                nodoActual = nodoActual.sig;
            }
        }
        return null;
    }

    public double minimo(DarValor<T> dameValor) {
        double min = Double.MAX_VALUE;
        NodoLista nodoActual = inicio;
        while (nodoActual != null) {
            if (dameValor.getTipoMonto(nodoActual.dato) < min) {
                min = dameValor.getTipoMonto(nodoActual.dato);
            }
            nodoActual = nodoActual.sig;
        }
        return min;
    }

}