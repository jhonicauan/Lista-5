package org.jhonicauan;

public class Fotogram implements PlataformaSocial{
    @Override
    public void compartilharPostagem(Postagem postagem) {
        if(!postagem.getTipo().getNome().equals("video")) {
            System.out.println("voce compartilhou a imagem" + postagem.getTitulo() + " no fotogram");
        }else{
            throw new RuntimeException("Não é possivel compartilhar videos no fotogram");
        }
    }

    @Override
    public void compartilharImagem(Postagem postagem) {
        if(!postagem.getTipo().getNome().equals("video")) {
            System.out.println("voce compartilhou a imagem" + postagem.getTitulo() + " no fotogram");
        }else{
            throw new RuntimeException("Não é possivel compartilhar videos no fotogram");
        }
    }

    @Override
    public void compartilharVideo(Postagem postagem) {
        throw new RuntimeException("Não é possivel compartilhar videos no fotogram");
    }
}
