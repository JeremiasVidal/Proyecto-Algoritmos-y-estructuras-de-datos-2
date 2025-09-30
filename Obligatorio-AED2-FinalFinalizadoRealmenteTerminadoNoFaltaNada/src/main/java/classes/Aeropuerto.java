package classes;

import estructuras.ListaGenerica;
import interfaz.ObjetoGenerico;

public class Aeropuerto implements ObjetoGenerico<Aeropuerto> {
    String codigo;
    String nombre;
    ListaGenerica<Aerolinea> aerolineas = new ListaGenerica<>();

    public Aeropuerto() {
    }

    public Aeropuerto(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public ListaGenerica<Aerolinea> getAerolineas() {
        return aerolineas;
    }

    @Override
    public String toString() {
        return codigo + ";" + nombre;
    }

    @Override
    public boolean esMayor(Aeropuerto dato) {
        if (dato.codigo.compareTo(codigo) < 0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean esMenor(Aeropuerto dato) {
        if (dato.codigo.compareTo(codigo) > 0) {
            return true;
        }
        return false;
    }

    @Override
    public int compareTo(Aeropuerto o) {
        return ObjetoGenerico.super.compareTo(o);
    }
}
