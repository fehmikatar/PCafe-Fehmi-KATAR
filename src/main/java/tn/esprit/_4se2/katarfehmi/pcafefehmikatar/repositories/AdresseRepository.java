package tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Adresse;

@Repository
public interface AdresseRepository extends JpaRepository<Adresse, Long> {
}
