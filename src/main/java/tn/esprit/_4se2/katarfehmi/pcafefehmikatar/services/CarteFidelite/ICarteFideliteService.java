package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.CarteFidelite;

import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.CarteFidelite;

import java.util.List;

public interface ICarteFideliteService {
    CarteFidelite addCarteFidelite(CarteFidelite cf);
    List<CarteFidelite> saveCarteFidelites(List<CarteFidelite> cartefidelites);
    CarteFidelite selectCarteFideliteByIDwithGet(long idClientCarteFidelite);
    CarteFidelite selectCarteFideliteByIDwithOrElse(long idClientCarteFidelite);
    List<CarteFidelite> selectAllCarteFidelite();
    void deleteCarteFidelite(CarteFidelite cf);
    void deleteAllCarteFidelite();
    void deleteCarteFideliteByID(long idClientCarteFidelite);
    long countingCarteFidelite();
    boolean verifCarteFideliteById(long idClientCarteFidelite);
}
