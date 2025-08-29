package org.jhonicauan;

import java.util.ArrayList;
import java.util.List;

public class BasePorto {
    private String nome;

    private List<Barco> barcosAtracados = new ArrayList<>();

    public BasePorto(String nome, List<Barco> barcosAtracados) {
        this.nome = nome;
        this.barcosAtracados = barcosAtracados;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Barco> getBarcosAtracados() {
        return barcosAtracados;
    }

    public void setBarcosAtracados(List<Barco> barcosAtracados) {
        this.barcosAtracados = barcosAtracados;
    }


    public void atracarBarco(Barco barco){
        barcosAtracados.add(barco);
    }

    public void desatracarBarco(Barco barco){
        barcosAtracados.remove(barco);
    }
}
