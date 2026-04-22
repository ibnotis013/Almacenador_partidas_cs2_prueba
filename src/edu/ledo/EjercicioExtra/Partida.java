package edu.ledo.EjercicioExtra;

import java.util.List;

public class Partida {

    boolean ganada;
    double acuaracy;
    double headshot;
    Armas preferedWearpon;
    List<String>highlight;

    public Partida(boolean ganada, double acuaracy, double headshot, Armas preferedWearpon, List<String> highlight) {
        this.ganada = ganada;
        this.acuaracy = acuaracy;
        this.headshot = headshot;
        this.preferedWearpon = preferedWearpon;
        this.highlight = highlight;
    }

    public boolean isGanada() {
        return ganada;
    }

    public void setGanada(boolean ganada) {
        this.ganada = ganada;
    }

    public double getAcuaracy() {
        return acuaracy;
    }

    public void setAcuaracy(double acuaracy) {
        this.acuaracy = acuaracy;
    }

    public double getHeadshot() {
        return headshot;
    }

    public void setHeadshot(double headshot) {
        this.headshot = headshot;
    }

    public Armas getPreferedWearpon() {
        return preferedWearpon;
    }

    public void setPreferedWearpon(Armas preferedWearpon) {
        this.preferedWearpon = preferedWearpon;
    }

    public List<String> getHighlight() {
        return highlight;
    }

    public void setHighlight(List<String> highlight) {
        this.highlight = highlight;
    }

    @Override
    public String toString() {
        return "Partida{" +
                "ganada=" + ganada +
                ", acuaracy=" + acuaracy +
                ", headshot=" + headshot +
                ", preferedWearpon='" + preferedWearpon + '\'' +
                ", highlight=" + highlight +
                '}';
    }


}
