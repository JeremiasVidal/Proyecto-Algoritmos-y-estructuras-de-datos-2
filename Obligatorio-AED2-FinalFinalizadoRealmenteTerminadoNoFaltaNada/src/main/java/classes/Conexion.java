package classes;

import estructuras.ListaGenerica;

public class Conexion {
    double kilometro;
    Aeropuerto aeropuertoOrigen;
    Aeropuerto aeropuertoDestino;

    ListaGenerica<Vuelo> vuelos;

    public Conexion(double kilometro, Aeropuerto aeropuertoOrigen, Aeropuerto aeropuertoDestino) {
        this.kilometro = kilometro;
        this.aeropuertoOrigen = aeropuertoOrigen;
        this.aeropuertoDestino = aeropuertoDestino;
        this.vuelos = new ListaGenerica<>();
    }

    public Conexion() {
    }

    public double getKilometro() {
        return kilometro;
    }


    public Aeropuerto getAeropuertoOrigen() {
        return aeropuertoOrigen;
    }

    public void setAeropuertoOrigen(Aeropuerto aeropuertoOrigen) {
        this.aeropuertoOrigen = aeropuertoOrigen;
    }

    public Aeropuerto getGetAeropuertoDestino() {
        return aeropuertoDestino;
    }

    public void setAeropuertoDestino(Aeropuerto getAeropuertoDestino) {
        this.aeropuertoDestino = getAeropuertoDestino;
    }

    public ListaGenerica<Vuelo> getVuelos() {
        return vuelos;
    }

    public Aeropuerto getAeropuertoDestino() {
        return aeropuertoDestino;
    }

    public void setGetAeropuertoDestino(Aeropuerto aeropuertoDestino) {
        this.aeropuertoDestino = aeropuertoDestino;
    }

    public void setVuelos(ListaGenerica<Vuelo> vuelos) {
        this.vuelos = vuelos;
    }

    public void agregarVuelos(Vuelo vuelo) {
        vuelos.agregarUltimo(vuelo);
    }

    public double getMinimoMinutos() {
        return this.vuelos.minimo(v -> v.getMinutos());
    }

    public boolean tieneVuelo() {
        return !getVuelos().esVacia();
    }
}
