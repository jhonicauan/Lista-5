package org.jhonicauan;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CinemaMain {
    public static void main(String[] args) {
        Cinema cinema = new Cinema(List.of(new Filme("Homem aranha",100d,16)));
        Scanner scanner = new Scanner(System.in);
        List<Ingresso> ingressos = new ArrayList<>();
        for(int i=0;i<2;i++){
            List<Character> letras = List.of('A','B','C','D','E','F');
            List<Integer> numeros = List.of(1,2,3,4,5);
            Filme filmeSelecionado;
            System.out.println("Qual filme deseja ver");
            String filme = scanner.nextLine();
            if(cinema.getFilmesDisponiveis().stream().noneMatch(filme1 ->filme1.getNome().equals(filme))){
                throw new RuntimeException("Esse filme nao existe");
            }else{
                filmeSelecionado = cinema.getFilmesDisponiveis().stream().filter(filme1 ->filme1.getNome().equals(filme)).findFirst().get();
            }
            System.out.println("Qual assento?");
            String assento = scanner.nextLine();
            if(letras.stream().anyMatch(l -> l.equals( assento.charAt(0))) && numeros.stream().anyMatch(n -> n == Character.getNumericValue(assento.charAt(1)))
            ) {
                ingressos.forEach(ingresso ->{
                    if(ingresso.getAssento().equals(assento)){
                        throw new RuntimeException("O asento nao esta disponivel");
                    }
                });
            }else{
                throw new RuntimeException("O assento nao existe");
            }

            System.out.println("Digite seu nome");
            String nome = scanner.nextLine();

            System.out.println("Digite sua idade");
            Integer idade = scanner.nextInt();
            scanner.nextLine();
            Cliente cliente = new Cliente(nome,idade);
            Ingresso ingresso = new Ingresso(cliente,filmeSelecionado,assento);
            ingressos.add(ingresso);
        }

    }
}
