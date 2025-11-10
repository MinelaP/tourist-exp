package unze.ptf.touristexp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import unze.ptf.touristexp.model.Guide;
import unze.ptf.touristexp.service.GuideService;

@Controller
@RequestMapping("/guides")
public class GuideController {

    private final GuideService guideService;

    public GuideController(GuideService guideService) {
        this.guideService = guideService;
    }

    @GetMapping
    public String listGuides(Model model) {
        model.addAttribute("guides", guideService.findAll());
        return "guides";
    }

    @GetMapping("/new")
    public String newGuideForm(Model model) {
        model.addAttribute("guide", new Guide());
        return "add_guide";
    }

    @PostMapping
    public String saveGuide(@ModelAttribute Guide guide) {
        guideService.save(guide);
        return "redirect:/guides";
    }

    @GetMapping("/edit/{id}")
    public String editGuide(@PathVariable Long id, Model model) {
        model.addAttribute("guide", guideService.findById(id));
        return "edit_guide";
    }

    @PostMapping("/update")
    public String updateGuide(@ModelAttribute Guide guide) {
        guideService.update(guide);
        return "redirect:/guides";
    }
}
