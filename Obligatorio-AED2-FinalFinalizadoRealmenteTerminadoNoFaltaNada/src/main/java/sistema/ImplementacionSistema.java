package sistema;

import classes.Aerolinea;
import classes.Aeropuerto;
import classes.Cliente;
import classes.Conexion;
import estructuras.ABBGenerico;
import estructuras.Grafo;
import interfaz.Categoria;
import interfaz.DarValor;
import interfaz.Retorno;
import interfaz.Sistema;

public class ImplementacionSistema implements Sistema {

    ABBGenerico<Cliente> clientes;
    ABBGenerico<Cliente> estandars;
    ABBGenerico<Cliente> frecuentes;
    ABBGenerico<Cliente> platinos;
    ABBGenerico<Aerolinea> aerolineas;
    Grafo aeropuertos;

    @Override
    public Retorno inicializarSistema(int maxAeropuertos, int maxAerolineas) {
        if (maxAeropuertos <= 5) {
            return Retorno.error1("Tiene que ser mayor a 5 para el aeropuerto");
        } else if (maxAerolineas <= 3) {
            return Retorno.error2("Tiene que ser mayor a 3 para la aerolinea");
        } else {
            clientes = new ABBGenerico<Cliente>();
            estandars = new ABBGenerico<Cliente>();
            frecuentes = new ABBGenerico<Cliente>();
            platinos = new ABBGenerico<Cliente>();
            aerolineas = new ABBGenerico<Aerolinea>(maxAerolineas);
            aeropuertos = new Grafo(maxAeropuertos);

            return Retorno.ok();
        }
    }

    private static boolean esVacioElString(String palabra) {
        return palabra == null || palabra.isBlank();
    }

    @Override
    public Retorno registrarPasajero(String cedula, String nombre, String telefono, Categoria categoria) {
        if (esVacioElString(cedula) || esVacioElString(nombre) || esVacioElString(telefono) || categoria == null) {
            return Retorno.error1("Ninguno de los datos puede ser vacios");
        }
        Cliente c = new Cliente(cedula, nombre, telefono, categoria);
        if (!c.validarCedula(cedula)) {
            return Retorno.error2("La cedula no tiene el formato correcto");
        } else if (clientes.existe(c)) {
            return Retorno.error3("Ya existe un pasajero registrado con esa cédula");
        } else {
            clientes.agregar(c);//log n
            if (categoria == Categoria.PLATINO) {
                platinos.agregar(c);//log n
            } else if (categoria == Categoria.FRECUENTE) {
                frecuentes.agregar(c);
            } else if (categoria == Categoria.ESTANDAR) {
                estandars.agregar(c);
            }
            return Retorno.ok("El pasajero fue registrado exitosamente");
        }
    }

    @Override
    public Retorno buscarPasajero(String cedula) {
        if (esVacioElString(cedula)) {
            return Retorno.error1("La cedula no puede ser vacia");
        }
        Cliente c = new Cliente(cedula, "", "", null);
        if (!c.validarCedula(cedula)) {
            return Retorno.error2("La cedula no tiene el formato correcto");
        }
        c = clientes.buscar(c);
        if (c == null) {
            return Retorno.error3("No existe un pasajero registrado con esa cédula");
        } else {
            return Retorno.ok(clientes.contarHastaObj(c), c.toString());
        }
    }

    @Override
    public Retorno listarPasajerosAscendente() {
        return Retorno.ok(clientes.imprimirAscendenteODescendente(true));
    }

    @Override
    public Retorno listarPasajerosPorCategoria(Categoria categoria) {
        if (categoria == Categoria.PLATINO) {
            return Retorno.ok(platinos.imprimirAscendenteODescendente(true));
        } else if (categoria == Categoria.FRECUENTE) {
            return Retorno.ok(frecuentes.imprimirAscendenteODescendente(true));
        } else {
            return Retorno.ok(estandars.imprimirAscendenteODescendente(true));
        }
    }

    @Override
    public Retorno registrarAerolinea(String codigo, String nombre) {
        if (aerolineas.getMaxCantidad() == 0) {
            return Retorno.error1("Ya esta el maximo de cupos para las Aerolineas.");
        } else if (esVacioElString(codigo) || esVacioElString(nombre)) {
            return Retorno.error2("El codigo o el nombre es vacio.");
        }
        Aerolinea aero = new Aerolinea(codigo, nombre);
        if (aerolineas.existe(aero)) {
            return Retorno.error3("Ya existe esa Aerolinea.");
        } else {
            aerolineas.agregar(aero);
            return Retorno.ok("Se agrego la Aerolinea correctamente.");
        }
    }

    @Override
    public Retorno listarAerolineasDescendente() {
        return Retorno.ok(aerolineas.imprimirAscendenteODescendente(false));
    }

    @Override
    public Retorno registrarAeropuerto(String codigo, String nombre) {
        if (aeropuertos.getCantMax() == 0) {
            return Retorno.error1("Ya esta el maximo de cupos para los Aeropuertos.");
        } else if (esVacioElString(codigo) || esVacioElString(nombre)) {
            return Retorno.error2("El codigo o el nombre es vacio.");
        }
        Aeropuerto aero = new Aeropuerto(codigo, nombre);
        if (aeropuertos.existeAeropuerto(aero)) {
            return Retorno.error3("Ya existe esa Aerolinea.");
        } else {
            aeropuertos.agregarAeropuerto(aero);
            return Retorno.ok("Se agrego el Aeropuerto correctamente.");
        }
    }

    @Override
    public Retorno registrarConexion(String codigoAeropuertoOrigen, String codigoAeropuertoDestino, double kilometros) {
        if (kilometros <= 0) {
            return Retorno.error1("Kilometros debe ser mayor a 0");
        } else if (esVacioElString(codigoAeropuertoDestino) || esVacioElString(codigoAeropuertoOrigen)) {
            return Retorno.error2("Los aeropuertos deben tener un codigo");
        } else if (!aeropuertos.existeAeropuerto(new Aeropuerto(codigoAeropuertoOrigen, ""))) {
            return Retorno.error3("El aeorpuerto de origen no existe");
        } else if (!aeropuertos.existeAeropuerto(new Aeropuerto(codigoAeropuertoDestino, ""))) {
            return Retorno.error4("El aeorpuerto de destino no existe");
        }
        if (aeropuertos.existeConexion(aeropuertos.buscarIndiceVertice(codigoAeropuertoOrigen),
                aeropuertos.buscarIndiceVertice(codigoAeropuertoDestino))) {
            return Retorno.error5("El aeorpuerto de destino no existe");
        }
        aeropuertos.registrarConexion(codigoAeropuertoOrigen, codigoAeropuertoDestino, kilometros);
        return Retorno.ok("La conexion fue exitosa");
    }

    @Override
    public Retorno registrarVuelo(String codigoAeropuertoOrigen, String codigoAeropuertoDestino, String codigoDeVuelo, double combustible, double minutos, double costoEnDolares, String codigoAerolinea) {
        if (combustible <= 0 || minutos <= 0 || costoEnDolares <= 0) {
            return Retorno.error1("Los valores tienen que ser mayores que cero");
        } else if (esVacioElString(codigoAeropuertoDestino) || esVacioElString(codigoAeropuertoOrigen) || esVacioElString(codigoDeVuelo) || esVacioElString(codigoAerolinea)) {
            return Retorno.error2("No dejar vacio");
        } else if (!aeropuertos.existeAeropuerto(new Aeropuerto(codigoAeropuertoOrigen, ""))) {
            return Retorno.error3("No existe el aeropuerto de origen");
        } else if (!aeropuertos.existeAeropuerto(new Aeropuerto(codigoAeropuertoDestino, ""))) {
            return Retorno.error4("No existe el aeropuerto de destino");
        } else if (!aerolineas.existe(new Aerolinea(codigoAerolinea, ""))) {
            return Retorno.error5("No existe la aerolínea indicada");
        } else if (!aeropuertos.existeConexion(aeropuertos.buscarIndiceVertice(codigoAeropuertoOrigen),
                aeropuertos.buscarIndiceVertice(codigoAeropuertoDestino))) {
            return Retorno.error6("No existe una conexión entre origen y destino");
        } else if (aeropuertos.existeVuelo(codigoDeVuelo, codigoAeropuertoOrigen, codigoAeropuertoDestino)) {
            return Retorno.error7("Ya existe un vuelo con ese código en esa conexión");
        } else {
            Aerolinea a = aerolineas.buscar(new Aerolinea(codigoAerolinea, ""));
            aeropuertos.registrarVuelo(codigoAeropuertoOrigen, codigoAeropuertoDestino, codigoDeVuelo, combustible, minutos, costoEnDolares, a);
            return Retorno.ok("Se registro vuelo");
        }
    }

    @Override
    public Retorno listadoAeropuertosCantDeEscalas(String codigoAeropuertoOrigen, int cantidad, String codigoAerolinea) {
        if (cantidad < 0) {
            return Retorno.error1("La cantidad es menor que cero");
        } else if (!aeropuertos.existeAeropuerto(new Aeropuerto(codigoAeropuertoOrigen, ""))) {
            return Retorno.error2("El aeropuerto no está registrado en el sistema");
        } else if (!aerolineas.existe(new Aerolinea(codigoAerolinea, ""))) {
            return Retorno.error3("La aerolínea no está registrada en el sistema");
        } else {
            Aerolinea aerolinea = aerolineas.buscar(new Aerolinea(codigoAerolinea, ""));
            Aeropuerto aeropuerto = aeropuertos.buscarAeropuerto(new Aeropuerto(codigoAeropuertoOrigen, ""));
            return Retorno.ok(aeropuertos.aeropuertoCantEscala(aeropuerto, cantidad, aerolinea).imprimirAscendenteODescendente(true));
        }
    }

    @Override
    public Retorno viajeCostoMinimoKilometros(String codigoCiudadOrigen, String codigoCiudadDestino) {
        if (esVacioElString(codigoCiudadDestino) || esVacioElString(codigoCiudadOrigen)) {
            return Retorno.error1("Codigo vacio");
        } else if (!aeropuertos.existeAeropuerto(new Aeropuerto(codigoCiudadOrigen, ""))) {
            return Retorno.error3("No existe aeropuerto origen");
        } else if (!aeropuertos.existeAeropuerto(new Aeropuerto(codigoCiudadDestino, ""))) {
            return Retorno.error4("No existe aeropuerto destino");
        } else if (!aeropuertos.existeCamino(codigoCiudadOrigen, codigoCiudadDestino)) {
            return Retorno.error2("No existe camino");
        } else {
            Grafo.ParaViajeCostoMinimo minimo = aeropuertos.costoMinimo(codigoCiudadOrigen,
                    codigoCiudadDestino,
                    c -> c.getKilometro(),
                    v -> true);
            return Retorno.ok((int) minimo.getValorNumerico(), minimo.getValorString());
        }
    }

    @Override
    public Retorno viajeCostoMinimoEnMinutos(String codigoAeropuertoOrigen, String codigoAeropuertoDestino) {
        if (esVacioElString(codigoAeropuertoOrigen) || esVacioElString(codigoAeropuertoDestino)) {
            return Retorno.error1("Codigo vacio");
        } else if (!aeropuertos.existeAeropuerto(new Aeropuerto(codigoAeropuertoOrigen, ""))) {
            return Retorno.error3("No existe aeropuerto origen");
        } else if (!aeropuertos.existeAeropuerto(new Aeropuerto(codigoAeropuertoDestino, ""))) {
            return Retorno.error4("No existe aeropuerto destino");
        } else if (!aeropuertos.existeCamino(codigoAeropuertoOrigen, codigoAeropuertoDestino)) {
            return Retorno.error2("No existe camino");
        } else {
            Grafo.ParaViajeCostoMinimo minimo = aeropuertos.costoMinimo(codigoAeropuertoOrigen,
                    codigoAeropuertoDestino,
                    conexionExplorada -> conexionExplorada.getMinimoMinutos(),
                    conexionExplorada -> conexionExplorada.tieneVuelo());
            return Retorno.ok((int) minimo.getValorNumerico(), minimo.getValorString());
        }
    }


}
