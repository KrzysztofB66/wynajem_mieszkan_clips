package org.example.model;

public class Mieszkanie {

    public int id;
    public int metraz;
    public int pokoje;
    public String garaz;
    public int cena;
    public int certainty;

    public Mieszkanie(int id,
                      int metraz,
                      int pokoje,
                      String garaz,
                      int cena,
                      int certainty) {

        this.id = id;
        this.metraz = metraz;
        this.pokoje = pokoje;
        this.garaz = garaz;
        this.cena = cena;
        this.certainty = certainty;
    }

    @Override
    public String toString() {
        return "Mieszkanie{" +
                "id=" + id +
                ", metraz=" + metraz +
                ", pokoje=" + pokoje +
                ", garaz='" + garaz + '\'' +
                ", cena=" + cena +
                ", certainty=" + certainty +
                '}';
    }
}