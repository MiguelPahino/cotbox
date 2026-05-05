package edu.teamrocket.cotbox.conductores;

import java.util.ArrayList;

public class Conductor {
    
    private String nombre = new String();
    private String matricula = new String();
    private String modelo = new String();
    private double valoracionMedia = 0d;
    private boolean ocupado = false;
    private  ArrayList<Byte> valoraciones = new ArrayList<>();

    public Conductor (String nombre){
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMatricula() {
        return matricula;
    }

    public double getValoracion() {
        return valoracionMedia;
    }

    public ArrayList<Byte> getValoraciones() {
        return valoraciones;
    };

    public String getModelo() {
        return modelo;
    }

    public int getNumeroValoraciones(){
        return this.getValoraciones().size();
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }

    public void setValoracion(Byte valoracion) {
        this.valoraciones.add(valoracion);
        this.calcularValoracionMedia();
    }

    public boolean isOcupado() {
        return ocupado;
    }

    private void calcularValoracionMedia(){
        this.valoracionMedia = getValoraciones()
        .stream()
        .mapToDouble(Byte::doubleValue)
        .average()
        .orElse(0.0);
    }
}
