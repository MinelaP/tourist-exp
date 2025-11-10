package unze.ptf.touristexp.service;

import org.springframework.stereotype.Service;
import unze.ptf.touristexp.model.Guide;
import unze.ptf.touristexp.repository.GuideRepository;
import java.util.List;

@Service
public class GuideService {
    private final GuideRepository guideRepository;

    public GuideService(GuideRepository guideRepository) {
        this.guideRepository = guideRepository;
    }

    public List<Guide> findAll() { return guideRepository.findAll(); }

    public Guide save(Guide guide) { return guideRepository.save(guide); }

    public Guide findById(Long id) {
        return guideRepository.findById(id).orElse(null);
    }

    public void update(Guide guide) { guideRepository.save(guide); }
}
