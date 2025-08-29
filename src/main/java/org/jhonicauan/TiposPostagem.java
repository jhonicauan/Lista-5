package org.jhonicauan;

public enum TiposPostagem {
    video("video"),
    imagem("imagem"),
    postagem("postagem");

    private final String nome;

    TiposPostagem(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }

}
