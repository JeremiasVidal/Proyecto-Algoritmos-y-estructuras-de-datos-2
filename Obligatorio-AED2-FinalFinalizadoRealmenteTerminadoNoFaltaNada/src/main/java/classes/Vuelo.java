package classes;

import estructuras.ListaGenerica;

public class Vuelo {

    String codigo;
    double combustible;
    double minutos;
    double costoDolar;

    Aerolinea aerolinea;

    public Vuelo() {
    }

    public Vuelo(String codigo, double combustible, double minutos, double costoDolar, Aerolinea aerolinea) {
        this.codigo = codigo;
        this.combustible = combustible;
        this.minutos = minutos;
        this.costoDolar = costoDolar;
        this.aerolinea = aerolinea;
    }

    public String getCodigo() {
        return codigo;
    }

    public Aerolinea getAerolinea() {
        return aerolinea;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getCombustible() {
        return combustible;
    }

    public void setCombustible(double combustible) {
        this.combustible = combustible;
    }

    public double getMinutos() {
        return minutos;
    }

    public void setMinutos(double minutos) {
        this.minutos = minutos;
    }

    public double getCostoDolar() {
        return costoDolar;
    }

    public void setCostoDolar(double costoDolar) {
        this.costoDolar = costoDolar;
    }

    public void setAerolinea(Aerolinea aerolinea) {
        this.aerolinea = aerolinea;
    }
}
