package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Commande;

import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Commande;

import java.util.List;

public interface ICommandeService {
    Commande addCommande(Commande cd);
    List<Commande> saveCommande(List<Commande> commandes);
    Commande selectCommandeByIDwithGet(long idCommande);
    Commande selectCommandeByIDwithOrElse(long idCommande);
    List<Commande> selectAllCommandes();
    void deleteCommande(Commande commande);
    void deleteAllCommande();
    void deleteCommandeByID(long idCommande);
    long countingCommandes();
    boolean verifCommandeById(long idCommande);
}
