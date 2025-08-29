package org.jhonicauan;

import java.util.List;

public class PortoGrande extends BasePorto{
    public PortoGrande(String nome, List<Barco> barcosAtracados) {
        super(nome, barcosAtracados);
    }

    @Override
    public void atracarBarco(Barco barco){
        if(barco.getTamanho() >= 10){
            System.out.println(barco.getNome() + " atracado no "+this.getNome());
            this.getBarcosAtracados().add(barco);
        }
    }
}
