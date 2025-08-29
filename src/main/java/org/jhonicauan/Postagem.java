package org.jhonicauan;

public class Postagem {
    private String titulo;
    private String descricao;
    private TiposPostagem tipo;

    public Postagem(String titulo, String descricao, TiposPostagem tipo) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.tipo = tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public TiposPostagem getTipo() {
        return tipo;
    }

    public void setTipo(TiposPostagem tipo) {
        this.tipo = tipo;
    }
}
