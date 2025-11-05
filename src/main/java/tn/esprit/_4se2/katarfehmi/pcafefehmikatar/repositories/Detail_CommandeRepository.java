package tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Detail_Commande;

@Repository
public interface Detail_CommandeRepository extends JpaRepository<Detail_Commande, Long> {
}
