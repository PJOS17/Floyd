package com.logistica;

import java.util.List;

public class ResultadoRuta {
    private String mensaje;
    private int distancia;
    private List<String> ruta;

    public ResultadoRuta(String mensaje, int distancia, List<String> ruta) {
        this.mensaje = mensaje;
        this.distancia = distancia;
        this.ruta = ruta;
    }

    public String getMensaje() { return mensaje; }
    public int getDistancia() { return distancia; }
    public List<String> getRuta() { return ruta; }
}
