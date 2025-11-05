package tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.CarteFidelite;

@Repository
public interface CarteFideliteRepository extends JpaRepository<CarteFidelite, Long> {
}
