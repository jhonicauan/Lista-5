package org.jhonicauan;

import java.util.List;

public class Cinema {
    private List<Filme> filmesDisponiveis;

    public Cinema(List<Filme> filmesDisponiveis) {
        this.filmesDisponiveis = filmesDisponiveis;
    }

    public List<Filme> getFilmesDisponiveis() {
        return filmesDisponiveis;
    }

    public void setFilmesDisponiveis(List<Filme> filmesDisponiveis) {
        this.filmesDisponiveis = filmesDisponiveis;
    }
}
