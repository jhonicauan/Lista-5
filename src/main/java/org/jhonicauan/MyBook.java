package org.jhonicauan;

public class MyBook implements PlataformaSocial{
    @Override
    public void compartilharPostagem(Postagem postagem) {
        System.out.println("voce compartilhou a postagem "+postagem.getTitulo()+" no Mybook");
    }

    @Override
    public void compartilharImagem(Postagem postagem) {
        System.out.println("voce compartilhou a imagem"+postagem.getTitulo()+" no Mybook");
    }

    @Override
    public void compartilharVideo(Postagem postagem) {
        System.out.println("voce compartilhou o video"+postagem.getTitulo()+" no Mybook");
    }


}
