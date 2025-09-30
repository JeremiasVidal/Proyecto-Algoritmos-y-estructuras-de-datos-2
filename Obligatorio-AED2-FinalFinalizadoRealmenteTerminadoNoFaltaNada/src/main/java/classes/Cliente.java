package classes;

import interfaz.Categoria;
import interfaz.ObjetoGenerico;

import java.util.regex.Pattern;

public class Cliente implements ObjetoGenerico<Cliente> {
    String cedula;
    String nombre;
    String telefono;
    Categoria categoria;

    public Cliente() {
    }

    public Cliente(String cedula, String nombre, String telefono, Categoria categoria) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
        this.categoria = categoria;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    @Override
    public String toString() {
        return getCedula() + ";" + getNombre() + ";" + getTelefono() + ";" + getCategoria().getTexto();
    }

    public boolean validarCedula(String c) {
        String compa = "([1-9][.]\\d{3}[.]\\d{3}[-][1-9])|([1-9]\\d{2}[.]\\d{3}[-][1-9])";
        //es para poder validar la cedula, funciona para las dos formas que se pide en la letra
        //
        return Pattern.matches(compa, c);//si entra en lo que se pide es true, sino es false
    }

    public int enumerarCedula(String ce) {
        ce = ce.replaceAll("-", "");
        ce = ce.replaceAll("\\.", "");
        return (Integer.parseInt(ce));
    }

    @Override
    public boolean esMayor(Cliente dato) {
        int cedulaPropia = enumerarCedula(cedula);
        int cedulaABuscar = enumerarCedula(dato.cedula);
        if (cedulaABuscar < cedulaPropia) {
            return true;
        }
        return false;
    }

    @Override
    public boolean esMenor(Cliente dato) {
        int cedulaPropia = enumerarCedula(cedula);
        int cedulaABuscar = enumerarCedula(dato.cedula);
        if (cedulaABuscar > cedulaPropia) {
            return true;
        }
        return false;
    }

    @Override
    public int compareTo(Cliente o) {
        return ObjetoGenerico.super.compareTo(o);
    }
}