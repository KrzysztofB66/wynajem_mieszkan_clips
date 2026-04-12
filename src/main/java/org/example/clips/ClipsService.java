package org.example.clips;
import net.sf.clipsrules.jni.*;
import org.example.model.Mieszkanie;
import java.util.*;

public class ClipsService {
    private Environment clips;

    public ClipsService() {
        clips = new Environment();
    }

    public void init() throws CLIPSException {
        clips.clear();
        clips.load("src/resources/clips/templates.clp");
        clips.load("src/resources/clips/rules.clp");
        clips.reset();
    }

    public void addMieszkanie(int id, String miasto, int cena, int pokoje) throws CLIPSException {
        String fact = String.format(
                "(mieszkanie (id %d) (miasto \"%s\") (cena %d) (pokoje %d))",
                id, miasto, cena, pokoje
        );
//        System.out.println(fact);
        clips.assertString(fact);
    }

    public void setPreferencje(String miasto, int maxCena, int minPokoje) throws CLIPSException {
        String fact = String.format(
                "(preferencje (miasto \"%s\") (max_cena %d) (min_pokoje %d))",
                miasto, maxCena, minPokoje
        );
//        System.out.println(fact);
        clips.assertString(fact);
    }

    public void run() throws CLIPSException {
        clips.run();
    }

    public List<Mieszkanie> getDopasowaneMieszkania() throws CLIPSException {

        List<Mieszkanie> lista = new ArrayList<>();

        MultifieldValue facts = (MultifieldValue) clips.eval(
                "(find-all-facts ((?f mieszkanie)) (eq ?f:dopasowane TRUE))"
        );

        for (int i = 0; i < facts.size(); i++) {

            FactAddressValue fact = (FactAddressValue) facts.get(i);

            int id = Integer.parseInt(fact.getSlotValue("id").toString());
            int cena = Integer.parseInt(fact.getSlotValue("cena").toString());
            int pokoje = Integer.parseInt(fact.getSlotValue("pokoje").toString());
            String miasto = fact.getSlotValue("miasto").toString().replace("\"", "");

            lista.add(new Mieszkanie(id, miasto, cena, pokoje));
        }

        return lista;
    }

    public void destroy() {
        try {
            clips.destroy();
        } catch (Exception ignored) {
        }
    }

    public List<String> getOferty() throws CLIPSException {

        List<String> out = new ArrayList<>();

        MultifieldValue facts = (MultifieldValue) clips.eval(
                "(find-all-facts ((?f oferta)) TRUE)"
        );

        for (int i = 0; i < facts.size(); i++) {

            FactAddressValue f = (FactAddressValue) facts.get(i);

            String line =
                    "Mieszkanie=" + f.getSlotValue("mieszkanie_id") +
                            ", parking=" + f.getSlotValue("parking") +
                            ", cena=" + f.getSlotValue("cena_koncowa");

            out.add(line);
        }

        return out;
    }
}
