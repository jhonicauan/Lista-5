package org.jhonicauan;

import java.util.Scanner;

public class RedesMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Titulo:");
            String titulo = scanner.nextLine();
            System.out.println("Descrição:");
            String descricao = scanner.nextLine();
            System.out.println("Tipo:");
            String tipo = scanner.nextLine();
            TiposPostagem tiposPostagem = TiposPostagem.valueOf(tipo);

            Postagem postagem = new Postagem(titulo,descricao,tiposPostagem);

            MyBook myBook = new MyBook();
            AnyTube anyTube = new AnyTube();
            Fotogram fotogram = new Fotogram();

            myBook.compartilharPostagem(postagem);
            fotogram.compartilharImagem(postagem);
            anyTube.compartilharVideo(postagem);
        }catch (Exception ex){
            System.out.println(ex.getLocalizedMessage());
        }
    }
}
