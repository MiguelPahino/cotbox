package edu.teamrocket.cotbox.conductores;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class PoolConductores {
    List<Conductor> poolConductores = new ArrayList<Conductor>();

    public PoolConductores(List<Conductor> poolConductores){
        this.poolConductores = poolConductores;
    }

    public List<Conductor> getPoolConductores() {
        return poolConductores;
    }

    public Conductor asignarConductor() {
        List<Conductor> conductoresLibres = getPoolConductores()
        .stream()
        .filter(x -> !x.isOcupado()).toList();
        
        if(conductoresLibres.isEmpty()){
            return null;
        }

        Conductor conductorLibre = conductoresLibres.get(ThreadLocalRandom.current().nextInt(conductoresLibres.size()));
        conductorLibre.setOcupado(true);
        return conductorLibre;
    }

    
}
