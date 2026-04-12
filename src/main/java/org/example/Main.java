package org.example;

import org.example.clips.ClipsService;
import org.example.model.Mieszkanie;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        ClipsService service = new ClipsService();

        try {
            service.init();

            // dane
            service.addMieszkanie(1, "Warszawa", 2500, 2);
            service.addMieszkanie(2, "Warszawa", 4000, 3);
            service.addMieszkanie(3, "Krakow", 2000, 2);

            // preferencje
            service.setPreferencje("Warszawa", 3000, 2);

            // uruchomienie reguł
            service.run();

            System.out.println("=== OFERTY ===");

            for (String o : service.getOferty()) {
                System.out.println(o);
            }

//            List<Mieszkanie> wyniki = service.getDopasowaneMieszkania();
//
//            System.out.println("=== DOPASOWANE MIESZKANIA ===");
//            for (Mieszkanie m : wyniki) {
//                System.out.println(m);
//            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            service.destroy();
        }
    }
}