package org.jhonicauan;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PersonagemMain {
    public static void main(String[] args) {
        Random random = new Random();

        Personagem protagonista = new Personagem("Jhoni",100,40);

        List<Personagem> inimigos = new ArrayList<Personagem>();
        inimigos.add(new Personagem("orc",50,10));
        inimigos.add(new Personagem("goblin",20,10));
        inimigos.add(new Personagem("chefao",50,30));

        boolean inimigosMortos = false;

        while (!inimigosMortos && protagonista.getVida() > 0){
            int inimigoNumber = random.nextInt(3);
            if(inimigos.get(inimigoNumber).getVida() > 0) {
                protagonista.atacar(inimigos.get(inimigoNumber));
            }
            inimigos.forEach(inimigo -> {
                if(inimigo.getVida() > 0){
                    inimigo.atacar(protagonista);
                }
            });
            inimigosMortos = inimigos.stream().allMatch(inimigo -> inimigo.getVida() <= 0);
        }

    }
}
