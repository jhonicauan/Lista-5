package org.jhonicauan;

public class Ingresso {
    private Cliente cliente;
    private  Filme filme;
    private String assento;

    public Ingresso(Cliente cliente, Filme filme, String assento) {
        if(cliente.getIdade() < filme.getIdadeMinima()){
            throw new RuntimeException("Voce nao tem idade guri");
        }
        this.cliente = cliente;
        this.filme = filme;
        this.assento = assento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public String getAssento() {
        return assento;
    }

    public void setAssento(String assento) {
        this.assento = assento;
    }
}
