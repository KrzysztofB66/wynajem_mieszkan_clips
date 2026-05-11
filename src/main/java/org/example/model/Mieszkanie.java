package org.example.model;

public class Mieszkanie {

    public int id;
    public int metraz;
    public int pokoje;
    public String garaz;
    public int cena;
    public int score;

    public Mieszkanie(int id,
                      int metraz,
                      int pokoje,
                      String garaz,
                      int cena,
                      int score) {

        this.id = id;
        this.metraz = metraz;
        this.pokoje = pokoje;
        this.garaz = garaz;
        this.cena = cena;
        this.score = score;
    }

    @Override
    public String toString() {
        return "Mieszkanie{" +
                "id=" + id +
                ", metraz=" + metraz +
                ", pokoje=" + pokoje +
                ", garaz='" + garaz + '\'' +
                ", cena=" + cena +
                ", score=" + score +
                '}';
    }
}