package unze.ptf.touristexp.data;

import unze.ptf.touristexp.model.*;
import java.util.ArrayList;
import java.util.List;

public class DemoData {

    public static List<Destination> getDestinations() {
        List<Destination> destinations = new ArrayList<>();

        Guide g1 = new Guide("Amir", "Bosnian", 5);
        Guide g2 = new Guide("Lejla", "English", 3);
        Guide g3 = new Guide("Selma", "German", 4);

        Destination sarajevo = new Destination("Sarajevo", "Bosna i Hercegovina", "Glavni grad BiH", 4.8);
        sarajevo.addTour(new Tour("Šetnja Baščaršijom", 25.0, "2h", g1));
        sarajevo.addTour(new Tour("Posjeta Tunelu spasa", 40.0, "3h", g2));
        sarajevo.addTour(new Tour("Historijski obilazak centra", 30.0, "2.5h", g3));

        destinations.add(sarajevo);

        // Dodaj ostale destinacije po istom principu

        return destinations;
    }
}
