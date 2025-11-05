package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.CarteFidelite;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.CarteFidelite;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories.CarteFideliteRepository;

import java.util.List;

@Service
@AllArgsConstructor

public class CarteFideliteService implements ICarteFideliteService {
    private CarteFideliteRepository carteFideliteRepository;

    @Override
    public CarteFidelite addCarteFidelite(CarteFidelite cf) {
        CarteFidelite carteFidelite = carteFideliteRepository.save(cf);
        return carteFidelite;
    }

    @Override
    public List<CarteFidelite> saveCarteFidelites(List<CarteFidelite> cartefidelites) {
        List<CarteFidelite> ListCarteFidelite = carteFideliteRepository.saveAll(cartefidelites);
        return ListCarteFidelite;
    }

    @Override
    public CarteFidelite selectCarteFideliteByIDwithGet(long idClientCarteFidelite) {
        CarteFidelite carteFidelite = carteFideliteRepository.findById(idClientCarteFidelite).get();
        return carteFidelite;
    }

    @Override
    public CarteFidelite selectCarteFideliteByIDwithOrElse(long idClientCarteFidelite) {
        CarteFidelite carteFideliteTest = CarteFidelite.builder().
                idClientCarteFidelite(0L).build();
        CarteFidelite carteFidelite = carteFideliteRepository.findById(idClientCarteFidelite).orElse(carteFideliteTest);

        return carteFidelite;
    }

    @Override
    public List<CarteFidelite> selectAllCarteFidelite() {
        List<CarteFidelite> carteFidelites = carteFideliteRepository.findAll();
        return carteFidelites;
    }

    @Override
    public void deleteCarteFidelite(CarteFidelite cf) {
        carteFideliteRepository.delete(cf);

    }

    @Override
    public void deleteAllCarteFidelite() {
        carteFideliteRepository.deleteAll();

    }

    @Override
    public void deleteCarteFideliteByID(long idClientCarteFidelite) {
        carteFideliteRepository.deleteById(idClientCarteFidelite);

    }

    @Override
    public long countingCarteFidelite() {
        carteFideliteRepository.count();
        return 0;
    }

    @Override
    public boolean verifCarteFideliteById(long idClientCarteFidelite) {
        carteFideliteRepository.existsById(idClientCarteFidelite);
        return false;
    }
}
