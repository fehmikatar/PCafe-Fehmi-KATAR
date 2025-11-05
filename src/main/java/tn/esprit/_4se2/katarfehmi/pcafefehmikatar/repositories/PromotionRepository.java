package tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Promotion;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {
}
