package org.jhonicauan;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MusicaMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Playlist playlist = new Playlist("placeholder",new ArrayList<>());
        MusicCloud cloud = new MusicCloud(List.of(new Musica("fuhr elise","bethooven"),new Musica("fita amarela","francisco alves")));

        try{
            System.out.println("Digite o nome da playlist");
            String nomePlay = scanner.nextLine();
            playlist.setNome(nomePlay);
            while(true) {
                System.out.println("Digite o nome da musica");
                String nomeMusica = scanner.nextLine();
                Musica musica = cloud.pesquisarMusica(nomeMusica);
                playlist.getMusicas().add(musica);
            }
        }catch (Exception ex){
            System.out.println(ex.getLocalizedMessage());
            System.out.println("playlist:");
            playlist.getMusicas().forEach(musica ->{
                System.out.println(musica.getTitulo());
            });
        }
    }
}
