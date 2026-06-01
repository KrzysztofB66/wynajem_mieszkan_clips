package org.example.clips;

import net.sf.clipsrules.jni.*;
import org.example.model.Mieszkanie;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ClipsService {

    private Environment clips;

    public ClipsService() {
        clips = new Environment();
    }

    public void init() throws CLIPSException {

        clips.clear();

        clips.load("src/main/resources/clips/templates.clp");
        clips.load("src/main/resources/clips/rules.clp");

        clips.reset();

        clips.loadFacts("src/main/resources/clips/apartments.clp");
    }

    public void setPreferencje(int minMetraz,
                               int maxMetraz,
                               int pokoje,
                               String garaz,
                               int minCena,
                               int maxCena) throws CLIPSException {

        String fact = String.format(
                "(preferencje " +
                        "(min_metraz %d) " +
                        "(max_metraz %d) " +
                        "(pokoje %d) " +
                        "(garaz %s) " +
                        "(min_cena %d) " +
                        "(max_cena %d))",

                minMetraz,
                maxMetraz,
                pokoje,
                garaz,
                minCena,
                maxCena
        );

        clips.assertString(fact);
    }

    public void run() throws CLIPSException {
        clips.run();
    }

    public void resetPreferencje() throws CLIPSException {

        clips.eval(
                "(do-for-all-facts ((?f preferencje)) TRUE (retract ?f))"
        );

        clips.eval(
                "(do-for-all-facts ((?f attribute)) TRUE (retract ?f))"
        );
    }

    public List<Mieszkanie> getWyniki() throws CLIPSException {

        List<Mieszkanie> out = new ArrayList<>();

        PrimitiveValue pv = clips.eval(
                "(find-all-facts ((?f attribute)) " +
                        "(eq ?f:name mieszkanie))"
        );

        MultifieldValue facts = (MultifieldValue) pv;

        for (int i = 0; i < facts.size(); i++) {

            FactAddressValue f =
                    (FactAddressValue) facts.get(i);

            int id =
                    Integer.parseInt(
                            f.getSlotValue("value").toString()
                    );

            int certainty =
                    (int) Double.parseDouble(
                            f.getSlotValue("certainty").toString()
                    );

            PrimitiveValue pvM = clips.eval(
                    "(find-all-facts ((?m mieszkanie)) (= ?m:id " + id + "))"
            );

            MultifieldValue mv = (MultifieldValue) pvM;

            FactAddressValue m =
                    (FactAddressValue) mv.get(0);

            int metraz =
                    Integer.parseInt(
                            m.getSlotValue("metraz").toString()
                    );

            int pokoje =
                    Integer.parseInt(
                            m.getSlotValue("pokoje").toString()
                    );

            String garaz =
                    m.getSlotValue("garaz").toString();

            int cena =
                    Integer.parseInt(
                            m.getSlotValue("cena").toString()
                    );

            out.add(new Mieszkanie(
                    id,
                    metraz,
                    pokoje,
                    garaz,
                    cena,
                    certainty
            ));
        }

        out.sort(
                Comparator.comparingInt(
                        (Mieszkanie m) -> m.certainty
                ).reversed()
        );

        return out;
    }

    public void destroy() {
        try {
            clips.destroy();
        } catch (Exception ignored) {
        }
    }
}