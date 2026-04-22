package edu.ledo.EjercicioExtra;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Principal {
    static void main() {





    List<Partida> partidaJugadas = new ArrayList<>();
    Map<String,List<Partida>> mapa=new HashMap<>();



    Partida partida1=new Partida(true,80.0,50.5,Armas.Aka47,new ArrayList<>());
    Partida partida2=new Partida(false,65.5,30.0,Armas.Deagle,new ArrayList<>());
    Partida partida3=new Partida(true,95.9,80.5,Armas.Awp,new ArrayList<>());

    partidaJugadas.add(partida1);
    partidaJugadas.add(partida2);
    partidaJugadas.add(partida3);


    mapa.put("13/11/2007",partidaJugadas);


        System.out.println(mapa);
}
}
