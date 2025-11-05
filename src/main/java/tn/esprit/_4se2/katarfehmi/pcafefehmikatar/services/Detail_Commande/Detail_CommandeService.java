package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Detail_Commande;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Detail_Commande;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories.Detail_CommandeRepository;

import java.util.List;

@Service
@AllArgsConstructor

public class Detail_CommandeService implements IDetail_Commande {

    private Detail_CommandeRepository detail_commandeRepository;

    @Override
    public Detail_Commande addDetail_Commande(Detail_Commande d) {
        Detail_Commande detail_commande = detail_commandeRepository.save(d);
        return detail_commande;
    }

    @Override
    public List<Detail_Commande> saveDetail_Commande(List<Detail_Commande> detailCommandes) {
        List<Detail_Commande> detail_commandes = detail_commandeRepository.saveAll(detailCommandes);
        return detail_commandes;
    }

    @Override
    public Detail_Commande selectDetail_CommandeByIDwithGet(long idDetailCommande) {
        Detail_Commande detail_commande = detail_commandeRepository.findById(idDetailCommande).get();
        return detail_commande;
    }

    @Override
    public Detail_Commande selectDetail_CommandeByIDwithOrElse(long idDetailCommande) {
        Detail_Commande detail_commandeTest = Detail_Commande.builder().
                idDetailCommande(0L).QuantiteArticle(0).build();
        Detail_Commande detail_commande = detail_commandeRepository.findById(idDetailCommande).orElse(detail_commandeTest);
        return detail_commande;
    }

    @Override
    public List<Detail_Commande> selectAllDetail_Commandes() {
        List<Detail_Commande> detail_commandes = detail_commandeRepository.findAll();
        return detail_commandes;
    }

    @Override
    public void deleteDetail_Commande(Detail_Commande detail_commande) {
        detail_commandeRepository.delete(detail_commande);

    }

    @Override
    public void deleteAllDetail_Commande() {
        detail_commandeRepository.deleteAll();

    }

    @Override
    public void deleteDetail_CommandeByID(long idDetailCommande) {
        detail_commandeRepository.deleteById(idDetailCommande);

    }

    @Override
    public long countingDetail_Commandes() {
        detail_commandeRepository.count();
        return 0;
    }

    @Override
    public boolean verifDetail_CommandeById(long idDetailCommande) {
        detail_commandeRepository.existsById(idDetailCommande);
        return false;
    }
}
