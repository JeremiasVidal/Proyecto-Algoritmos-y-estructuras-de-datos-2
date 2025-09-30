package interfaz;

public interface ObjetoGenerico<T> {

    boolean esMayor(T dato);

    boolean esMenor(T dato);

    default int compareTo(T o) {
        if (esMayor(o)) return 1;
        else if (esMenor(o)) return -1;
        else return 0;//si es igual
    }

}
