package org.example.model;

public class Mieszkanie {
    public int id;
    public String miasto;
    public int cena;
    public int pokoje;

    public Mieszkanie(int id, String miasto, int cena, int pokoje) {
        this.id = id;
        this.miasto = miasto;
        this.cena = cena;
        this.pokoje = pokoje;
    }

    @Override
    public String toString() {
        return "Mieszkanie{" +
                "id=" + id +
                ", miasto='" + miasto + '\'' +
                ", cena=" + cena +
                ", pokoje=" + pokoje +
                '}';
    }
}
