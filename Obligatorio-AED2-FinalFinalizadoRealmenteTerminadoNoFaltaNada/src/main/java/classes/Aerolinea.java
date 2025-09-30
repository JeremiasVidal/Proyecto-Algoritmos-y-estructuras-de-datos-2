package classes;

import estructuras.ListaGenerica;
import interfaz.ObjetoGenerico;

public class Aerolinea implements ObjetoGenerico<Aerolinea> {
    String codigo;
    String nombre;
    ListaGenerica<Vuelo> vuelos = new ListaGenerica<>();
    ListaGenerica<Aeropuerto> aeropuertos = new ListaGenerica<>();

    public Aerolinea(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public Aerolinea() {
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public ListaGenerica<Vuelo> getVuelos() {
        return vuelos;
    }

    public ListaGenerica<Aeropuerto> getAeropuertos() {
        return aeropuertos;
    }

    @Override
    public String toString() {
        return getCodigo() + ";" + getNombre();
    }

    @Override
    public boolean esMayor(Aerolinea dato) {
        if (dato.codigo.compareTo(codigo) < 0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean esMenor(Aerolinea dato) {
        if (dato.codigo.compareTo(codigo) > 0) {
            return true;
        }
        return false;
    }

    @Override
    public int compareTo(Aerolinea o) {
        return ObjetoGenerico.super.compareTo(o);
    }
}
