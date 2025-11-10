package unze.ptf.touristexp.controller;

import org.springframework.web.bind.annotation.*;
import unze.ptf.touristexp.model.Guide;
import unze.ptf.touristexp.service.GuideService;
import java.util.List;

@RestController
@RequestMapping("/api/guides")
public class GuideRestController {

    private final GuideService guideService;

    public GuideRestController(GuideService guideService) {
        this.guideService = guideService;
    }

    @GetMapping
    public List<Guide> getAllGuides() {
        return guideService.findAll();
    }

    @PostMapping
    public Guide addGuide(@RequestBody Guide guide) {
        return guideService.save(guide);
    }
}
