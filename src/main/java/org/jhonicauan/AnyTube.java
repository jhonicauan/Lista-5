package org.jhonicauan;

public class AnyTube implements PlataformaSocial{
    @Override
    public void compartilharPostagem(Postagem postagem) {
        if(!postagem.getTipo().getNome().equals("imagem")) {
            System.out.println("voce compartilhou o video" + postagem.getTitulo() + " no anytube");
        }else{
            throw new RuntimeException("Não é possivel postar imagens no anytube");
        }
    }

    @Override
    public void compartilharImagem(Postagem postagem) {
        throw new RuntimeException("Não é possivel postar imagens no anytube");
    }

    @Override
    public void compartilharVideo(Postagem postagem) {
        if(!postagem.getTipo().getNome().equals("imagem")) {
            System.out.println("voce compartilhou o video" + postagem.getTitulo() + " no anytube");
        }else{
            throw new RuntimeException("Não é possivel postar imagens no anytube");
        }
    }
}
