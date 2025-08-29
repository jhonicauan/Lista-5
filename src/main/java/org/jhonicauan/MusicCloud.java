package org.jhonicauan;

import java.util.List;

public class MusicCloud {
    private List<Musica> musicasDisponiveis;

    public MusicCloud(List<Musica> musicasDisponiveis) {
        this.musicasDisponiveis = musicasDisponiveis;
    }

    public List<Musica> getMusicasDisponiveis() {
        return musicasDisponiveis;
    }

    public void setMusicasDisponiveis(List<Musica> musicasDisponiveis) {
        this.musicasDisponiveis = musicasDisponiveis;
    }

    public Musica pesquisarMusica(String musicaNome) {
        if (this.musicasDisponiveis.stream().noneMatch(musica -> musica.getTitulo().equals(musicaNome))) {
            throw new RuntimeException("A musica " + musicaNome + " Não foi encontrada no sistema");
        }else{
            return this.musicasDisponiveis.stream().filter(musica ->  musica.getTitulo().equals(musicaNome)).findFirst().get();
        }
    }
}