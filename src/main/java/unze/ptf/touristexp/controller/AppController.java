package unze.ptf.touristexp.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import unze.ptf.touristexp.data.DemoData;
import unze.ptf.touristexp.model.Destination;

import java.util.List;

@Controller
public class AppController {

    @GetMapping("/destinacije")
    public String listDestinations(Model model) {
        List<Destination> destinations = DemoData.getDestinations();
        model.addAttribute("destinations", destinations);
        return "destinacije";
    }

    @GetMapping("/ture")
    public String listTours(Model model) {
        List<Destination> destinations = DemoData.getDestinations();
        model.addAttribute("destinations", destinations);
        return "ture";
    }

    @GetMapping("/detalji_destinacije/{id}")
    public String showDestination(@PathVariable int id, Model model) {
        Destination found = DemoData.getDestinations()
                .stream().filter(d -> d.getId() == id)
                .findFirst().orElse(null);

        model.addAttribute("destination", found);
        return "detalji_destinacije";
    }
}
