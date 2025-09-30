package estructuras;

import interfaz.ObjetoGenerico;

public class ABBGenerico<T extends ObjetoGenerico<T>> {
    int maxCantidad;

    private class NodoABBGenerico {
        private T dato;
        private NodoABBGenerico izq;
        private NodoABBGenerico der;

        public NodoABBGenerico(T dato) {
            this.dato = dato;
        }
    }

    public ABBGenerico() {
    }

    public ABBGenerico(int cantMAx) {
        this.maxCantidad = cantMAx;
    }

    public void restarMaxCant() {
        this.maxCantidad--;
    }

    public int getMaxCantidad() {
        return maxCantidad;
    }

    private NodoABBGenerico raiz;

    public boolean existe(T dato) {
        return existe(dato, raiz);
    }

    private boolean existe(T dato, NodoABBGenerico nodo) {
        if (nodo == null) {
            return false;
        } else if (dato.esMenor(nodo.dato)) {
            return existe(dato, nodo.izq);
        } else if (dato.esMayor(nodo.dato)) {
            return existe(dato, nodo.der);
        } else {
            return true;
        }
    }

    public T buscar(T dato) {
        return buscar(dato, raiz);
    }

    private T buscar(T dato, NodoABBGenerico nodoActual) {
        if (nodoActual == null) {
            return null;
        } else {
            if (nodoActual.dato.esMayor(dato)) {
                return buscar(dato, nodoActual.izq);
            } else if (nodoActual.dato.esMenor(dato)) {
                return buscar(dato, nodoActual.der);
            } else {
                return nodoActual.dato;
            }
        }
    }

    public String imprimirAscendenteODescendente(boolean ascen) {
        StringBuilder e = new StringBuilder();
        if (raiz == null) {
            return "";
        } else {
            StringBuilder str = new StringBuilder(imprimirOrdenado(raiz, e, ascen));
            return str.substring(0, str.length() - 1);
        }
    }

    private StringBuilder imprimirOrdenado(NodoABBGenerico nodo, StringBuilder a, boolean asc) {
        if (nodo == null) {
            return null;
        }
        if (asc) {
            imprimirOrdenado(nodo.izq, a, asc);
            a.append(nodo.dato.toString());
            a.append("|");
            imprimirOrdenado(nodo.der, a, asc);
        } else {
            imprimirOrdenado(nodo.der, a, asc);
            a.append(nodo.dato.toString());
            a.append("|");
            imprimirOrdenado(nodo.izq, a, asc);
        }
        return a;
    }

    public void agregar(T datoAgregar) {
        this.raiz = agregar(raiz, datoAgregar);
        restarMaxCant();
    }

    private NodoABBGenerico agregar(NodoABBGenerico nodo, T dato) throws Error {
        if (nodo == null) {
            return new NodoABBGenerico(dato);
        } else if (dato.esMayor(nodo.dato)) {
            nodo.der = agregar(nodo.der, dato);
            return nodo;
        } else if (dato.esMenor(nodo.dato)) {
            nodo.izq = agregar(nodo.izq, dato);
            return nodo;
        } else {
            throw new Error("No se puede duplicado");
        }
    }

    public int contarHastaObj(T dato) {//cuenta la cantidad de recorridos que se hizo
        int contame = 0;
        return contarHastaObjRec(raiz, dato, contame);
    }

    private int contarHastaObjRec(NodoABBGenerico nodo, T dato, int contame) {
        if (nodo == null) {
            return contame;
        } else {
            if (dato.equals(nodo.dato)) {
                return contame;
            } else {
                contame++;
            }
            if (dato.compareTo(nodo.dato) > 0) {
                return contarHastaObjRec(nodo.der, dato, contame);
            } else {
                return contarHastaObjRec(nodo.izq, dato, contame);
            }
        }
    }


}
