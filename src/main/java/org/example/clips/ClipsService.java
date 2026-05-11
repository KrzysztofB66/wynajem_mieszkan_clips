package org.example.clips;

import net.sf.clipsrules.jni.*;
import org.example.model.Mieszkanie;

import java.util.ArrayList;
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
        clips.load("src/main/resources/clips/weights.clp");

        clips.reset();
    }

    public void addMieszkanie(int id,
                              int metraz,
                              int pokoje,
                              String garaz,
                              int cena) throws CLIPSException {

        String fact = String.format(
                "(mieszkanie " +
                        "(id %d) " +
                        "(metraz %d) " +
                        "(pokoje %d) " +
                        "(garaz %s) " +
                        "(cena %d))",

                id,
                metraz,
                pokoje,
                garaz,
                cena
        );

        System.out.println(fact);

        clips.assertString(fact);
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

        System.out.println(fact);

        clips.assertString(fact);
    }

    public void run() throws CLIPSException {
        clips.run();
    }

    public List<Mieszkanie> getWyniki() throws CLIPSException {

        List<Mieszkanie> out = new ArrayList<>();

        PrimitiveValue pv = clips.eval(
                "(find-all-facts ((?f mieszkanie)) TRUE)"
        );

        MultifieldValue facts = (MultifieldValue) pv;

        for (int i = 0; i < facts.size(); i++) {

            FactAddressValue f =
                    (FactAddressValue) facts.get(i);

            int id =
                    Integer.parseInt(
                            f.getSlotValue("id").toString());

            int metraz =
                    Integer.parseInt(
                            f.getSlotValue("metraz").toString());

            int pokoje =
                    Integer.parseInt(
                            f.getSlotValue("pokoje").toString());

            String garaz =
                    f.getSlotValue("garaz")
                            .toString();

            int cena =
                    Integer.parseInt(
                            f.getSlotValue("cena").toString());

            int score =
                    Integer.parseInt(
                            f.getSlotValue("score").toString());

            out.add(
                    new Mieszkanie(
                            id,
                            metraz,
                            pokoje,
                            garaz,
                            cena,
                            score
                    )
            );
        }

        return out;
    }

    public void destroy() {
        try {
            clips.destroy();
        } catch (Exception ignored) {
        }
    }
}