package unze.ptf.touristexp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import unze.ptf.touristexp.model.Guide;

public interface GuideRepository extends JpaRepository<Guide, Long> {
}
