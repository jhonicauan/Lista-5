package org.jhonicauan;

import java.util.ArrayList;
import java.util.List;

public class BarcosMain {
    public static void main(String[] args) {
        PortoGrande portoGrande = new PortoGrande("Porto grande",new ArrayList<>());
        PortoPequeno portoPequeno = new PortoPequeno("Porto pequeno",new ArrayList<>());
        List<Barco> barcos = new ArrayList<>();
        barcos.add(new Barco("barco 1",10));
        barcos.add(new Barco("barco 2",2));
        barcos.add(new Barco("barco 3",11));
        barcos.add(new Barco("barco 4",16));
        barcos.add(new Barco("barco 5",1));
        barcos.forEach(barco ->{
            if(barco.getTamanho() <= 10){
                portoPequeno.atracarBarco(barco);
            }else{
                portoGrande.atracarBarco(barco);
            }
        });


    }
}
