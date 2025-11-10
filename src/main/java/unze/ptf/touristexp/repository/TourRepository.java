package unze.ptf.touristexp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import unze.ptf.touristexp.model.Tour;

public interface TourRepository extends JpaRepository<Tour, Long> {
}
