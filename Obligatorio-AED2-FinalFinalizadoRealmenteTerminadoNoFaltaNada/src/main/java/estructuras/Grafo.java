package estructuras;

import classes.*;
import interfaz.DarValor;
import interfaz.Predicado;

public class Grafo {
    private Aeropuerto[] aeropuertos;
    private Arista[][] aristas;
    private int cantMax;

    class Arista {
        public boolean existe;
        Conexion conexion;
    }

    class InfoSalto {
        Arista vExplorar;
        int cantSaltitos;

        public InfoSalto(Arista verticeExplorar, int cantSaltos) {
            this.vExplorar = verticeExplorar;
            this.cantSaltitos = cantSaltos;
        }
    }

    public class ParaViajeCostoMinimo {
        double valorNumerico;
        String valorString;

        public ParaViajeCostoMinimo(double valorNumerico, String valorString) {
            this.valorNumerico = valorNumerico;
            this.valorString = valorString;
        }

        public double getValorNumerico() {
            return valorNumerico;
        }

        public String getValorString() {
            return valorString;
        }
    }

    public Grafo(int cantAeropuertos) {
        cantMax = cantAeropuertos;
        this.aeropuertos = new Aeropuerto[cantAeropuertos];
        aristas = new Arista[cantAeropuertos][cantAeropuertos];
        for (int i = 0; i < cantAeropuertos; i++) {
            for (int j = 0; j < cantAeropuertos; j++) {
                aristas[i][j] = new Arista();
            }
        }
    }

    public boolean agregarAeropuerto(Aeropuerto aero) {
        if (aero == null || existeAeropuerto(aero)) {
            return false;
        }
        for (int i = 0; i < aeropuertos.length; i++) {
            if (aeropuertos[i] == null) {
                aeropuertos[i] = aero;
                cantMax--;
                return true;
            }
        }
        return false;
    }

    public int getCantMax() {
        return cantMax;
    }

    public boolean existeAeropuerto(Aeropuerto aero) {
        for (Aeropuerto aeropuerto : aeropuertos) {
            if (aeropuerto == null) {
                return false;
            } else if (aeropuerto.getCodigo().equals(aero.getCodigo())) {
                return true;
            }
        }
        return false;
    }

    public Aeropuerto buscarAeropuerto(Aeropuerto aero) {
        for (Aeropuerto aeropuerto : aeropuertos) {
            if (aeropuerto == null) {
                return null;
            }
            if (aeropuerto.getCodigo().equals(aero.getCodigo())) {
                return aeropuerto;
            }
        }
        return null;
    }

    public boolean registrarConexion(String origen, String destino, double kilometros) {
        Aeropuerto aOrigen = buscarAeropuerto(new Aeropuerto(origen, ""));
        Aeropuerto aDestino = buscarAeropuerto(new Aeropuerto(destino, ""));
        if (aOrigen == null || aDestino == null) {
            return false;
        }
        int indxOrigen = buscarIndiceVertice(origen);
        int indxDestino = buscarIndiceVertice(destino);
        Conexion c = new Conexion(kilometros, aOrigen, aDestino);
        if (existeConexion(indxOrigen, indxDestino)) {
            return false;
        }
        aristas[indxOrigen][indxDestino].existe = true;
        aristas[indxOrigen][indxDestino].conexion = c;
        return true;
    }

    public boolean existeConexion(int origen, int destino) {
        return this.aristas[origen][destino].existe;
    }

    public boolean existeVuelo(String codigoVuelo, String codOrigen, String codDestino) {
        for (int i = 0; i < aristas.length; i++) {
            for (int j = 0; j < aristas.length; j++) {
                if (aristas[i][j] == null) {
                    return false;
                }
                if (aristas[i][j].conexion != null && aristas[i][j].conexion.getAeropuertoOrigen().getCodigo().equals(codOrigen) &&
                        aristas[i][j].conexion.getGetAeropuertoDestino().getCodigo().equals(codDestino)) {
                    ListaGenerica<Vuelo> vue = aristas[i][j].conexion.getVuelos();
                    if (!vue.esVacia()) {
                        for (int k = 0; k < vue.getLargo(); k++) {
                            Vuelo v = vue.getPorIndice(k);
                            if (v != null) {
                                if (v.getCodigo().equals(codigoVuelo)) {
                                    return true;
                                }
                            }
                        }
                    }

                }
            }
        }
        return false;
    }

    public boolean registrarVuelo(String aOrigen, String aDestino, String vuelo, double combustible, double minutos, double costoEnDolares, Aerolinea aerolinea) {
        Vuelo v = new Vuelo(vuelo, combustible, minutos, costoEnDolares, aerolinea);
        int vOrigen = buscarIndiceVertice(aOrigen);
        int vDestino = buscarIndiceVertice(aDestino);
        if (!existeConexion(vOrigen, vDestino)) {
            return false;
        }
        aristas[vOrigen][vDestino].conexion.agregarVuelos(v);
        return true;
    }

    public ABBGenerico<Aeropuerto> aeropuertoCantEscala(Aeropuerto aeropuerto, int cantidadSaltos, Aerolinea aerolinea) {
        ABBGenerico<Aeropuerto> aeropu = new ABBGenerico<>();
        ListaGenerica<InfoSalto> aristasSaltos = new ListaGenerica<>();
        boolean[] visitados = new boolean[aeropuertos.length];
        int indexOrigen = buscarIndiceVertice(aeropuerto.getCodigo());
        int indexSumando = 0;
        aristasSaltos.agregarUltimo(new InfoSalto(aristas[indexOrigen][indexSumando], 0));
        aeropu.agregar(aeropuerto);

        while (!aristasSaltos.esVacia()) {
            InfoSalto infoSalto = aristasSaltos.removerInicio();
            Conexion conexion = infoSalto.vExplorar.conexion;
            int saltitos = infoSalto.cantSaltitos;
            int siguiente = 0;
            if (conexion != null && !conexion.getVuelos().esVacia() && saltitos != cantidadSaltos) {
                for (int i = 0; i < conexion.getVuelos().getLargo(); i++) {
                    Vuelo vue = conexion.getVuelos().getPorIndice(i);
                    if (vue.getAerolinea().getCodigo().equals(aerolinea.getCodigo())) {
                        siguiente = buscarIndiceVertice(conexion.getGetAeropuertoDestino().getCodigo());
                        if (siguiente != -1 && !visitados[siguiente]) {
                            aeropu.agregar(conexion.getGetAeropuertoDestino());
                            visitados[siguiente] = true;
                            for (int destino = 0; destino < aeropuertos.length; destino++) {
                                if (existeConexion(siguiente, destino)) {
                                    aristasSaltos.agregarUltimo(new InfoSalto(aristas[siguiente][destino], saltitos + 1));
                                }
                            }
                        }
                    }
                }
            }
            if (indexSumando != aristas.length - 1 && aristasSaltos.esVacia()) {
                indexSumando++;
                aristasSaltos.agregarUltimo(new InfoSalto(aristas[indexOrigen][indexSumando], 0));
            }
        }
        return aeropu;
    }

    public int buscarIndiceVertice(String indice) {
        for (int i = 0; i < aeropuertos.length; i++) {
            Aeropuerto a = aeropuertos[i];
            if (a != null && a.getCodigo().equals(indice))
                return i;
        }
        return -1;
    }

    public boolean existeCamino(String origen, String destiny) {
        ListaGenerica<Arista> aristasss = new ListaGenerica<>(); //somossssss sepientesssss
        boolean[] visitados = new boolean[aeropuertos.length];
        int indexOrigen = buscarIndiceVertice(origen);
        int indexFinal = buscarIndiceVertice(destiny);
        int indexSumando = 0;
        aristasss.agregarUltimo(aristas[indexOrigen][indexSumando]);

        while (!aristasss.esVacia()) {
            Arista ari = aristasss.removerInicio();
            Conexion conexion = ari.conexion;
            int siguiente = 0;
            if (conexion != null && !conexion.getVuelos().esVacia()) {
                for (int i = 0; i < conexion.getVuelos().getLargo(); i++) {
                    siguiente = buscarIndiceVertice(conexion.getGetAeropuertoDestino().getCodigo());
                    if (siguiente != -1 && !visitados[siguiente]) {
                        visitados[siguiente] = true;
                        for (int destino = 0; destino < aeropuertos.length; destino++) {
                            if (existeConexion(buscarIndiceVertice(String.valueOf(siguiente + 1)), buscarIndiceVertice(String.valueOf(destino + 1)))) {
                                if (destino == indexFinal) {
                                    return true;
                                }
                                aristasss.agregarUltimo(aristas[siguiente][destino]);
                            }
                        }
                    }
                }
            }
            if (indexSumando != aristas.length - 1 && aristasss.esVacia()) {
                indexSumando++;
                aristasss.agregarUltimo(aristas[indexOrigen][indexSumando]);
            }
        }
        return false;
    }

    public ParaViajeCostoMinimo costoMinimo(String origen, String destino, DarValor<Conexion> d, Predicado<Conexion> puedoUsarConexion) {
        int idxOrigen = buscarIndiceVertice(origen);
        int idxDestino = buscarIndiceVertice(destino);

        int[] padres = new int[aeropuertos.length];
        boolean[] visitados = new boolean[aeropuertos.length];
        double[] distancias = new double[aeropuertos.length];
        for (int i = 0; i < aeropuertos.length; i++) {
            distancias[i] = Double.MAX_VALUE;
            visitados[i] = false;
            padres[i] = -1;
        }
        distancias[idxOrigen] = 0;
        padres[idxOrigen] = idxOrigen;
        while (!puedoLlegarYVisitado(visitados, padres)) {
            int idxAExplorar = verticeDeMenorCostoNoVisitado(distancias, visitados);
            double distancia = distancias[idxAExplorar];
            for (int ady = 0; ady < aeropuertos.length; ady++) {
                if (existeConexion(idxAExplorar, ady)
                        && puedoUsarConexion.cumpleCondicion(aristas[idxAExplorar][ady].conexion)) {
                    double valor = d.getTipoMonto(aristas[idxAExplorar][ady].conexion);
                    double valorTotal = distancia + valor;
                    if (valorTotal < distancias[ady]) {
                        distancias[ady] = valorTotal;
                        padres[ady] = idxAExplorar;
                    }
                }
            }
            visitados[idxAExplorar] = true;
        }

        return new ParaViajeCostoMinimo(distancias[idxDestino], ListarCamino(idxOrigen, idxDestino, padres));
    }

    private boolean puedoLlegarYVisitado(boolean[] visitados, int[] padres) {
        for (int i = 0; i < visitados.length; ++i) {
            if (!visitados[i] && padres[i] != -1) {
                return false;
            }
        }
        return true;
    }

    private int verticeDeMenorCostoNoVisitado(double[] distancias, boolean[] visitados) {
        int idxMin = -1;
        double dMin = Double.MAX_VALUE;
        for (int i = 0; i < distancias.length; ++i) {
            if (distancias[i] <= dMin && !visitados[i]) {
                dMin = distancias[i];
                idxMin = i;
            }
        }
        return idxMin;
    }

    private String ListarCamino(int idxOrigen, int idxDestino, int[] padres) {
        ListaGenerica<Aeropuerto> aero = new ListaGenerica<>();
        if (padres[idxDestino] == -1) {
            return null;
        } else {
            for (int i = idxDestino; i != idxOrigen; i = padres[i]) {
                aero.agregarInicio(aeropuertos[i]);
            }
            aero.agregarInicio(aeropuertos[idxOrigen]);
            String imp = aero.imprimir();
            return imp.substring(0, imp.length() - 1);
        }
    }


}
