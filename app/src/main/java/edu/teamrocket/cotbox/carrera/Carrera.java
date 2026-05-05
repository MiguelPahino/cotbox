package edu.teamrocket.cotbox.carrera;

import java.util.Optional;

import edu.teamrocket.cotbox.conductores.Conductor;
import edu.teamrocket.cotbox.conductores.PoolConductores;
import edu.teamrocket.cotbox.tarifa.Tarifa;

public class Carrera {
    private String tarjetaCredito = new String();
    private String origen = new String();
    private String destino = new String();
    private double distancia = 0d;
    private int tiempoEstimado = 0;
    private int tiempoCarrera = 0;
    private double costeTotal = 0d;
    private int propina = 0;

    Conductor conductor;

    public Carrera(String tarjetaCredito){
        this.tarjetaCredito = tarjetaCredito;
    }

    public Optional<Conductor> getConductor() {
        return Optional.ofNullable(conductor);
    }

    public void asignarConductor(PoolConductores conductores) {
        this.conductor = conductores.asignarConductor();
    }

    public String getTarjetaCredito() {
        return tarjetaCredito;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public double getDistancia() {
        return distancia;
    }

    public int getTiempoEsperado() {
        return tiempoEstimado;
    }

    public int getTiempoCarrera() {
        return tiempoCarrera;
    }

    public double getCosteEsperado() {
        return Tarifa.getCosteTotalEsperado(this);
    }

    public int getPropina() {
        return propina;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public void setTiempoEsperado(int tiempoEstimado) {
        this.tiempoEstimado = tiempoEstimado;
    }

    public void setTiempoCarrera(int tiempoCarrera) {
        this.tiempoCarrera = tiempoCarrera;
    }

    public void recibirPropina(int propina) {
        this.propina = propina;
    }
    
    public void realizarPago(double pago) {
		this.costeTotal = pago;
	}

    

    public double getCosteTotal() {
        return costeTotal + propina;
    }

    public void liberarConductor(){
        getConductor().get().setOcupado(false);
    }

    

}
