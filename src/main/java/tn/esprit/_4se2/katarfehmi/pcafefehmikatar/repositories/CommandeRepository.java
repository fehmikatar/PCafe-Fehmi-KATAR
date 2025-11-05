package tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Commande;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {
}
