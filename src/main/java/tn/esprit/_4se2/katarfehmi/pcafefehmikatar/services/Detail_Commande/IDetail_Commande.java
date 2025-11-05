package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Detail_Commande;

import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Detail_Commande;

import java.util.List;

public interface IDetail_Commande {
    Detail_Commande addDetail_Commande(Detail_Commande d);
    List<Detail_Commande> saveDetail_Commande(List<Detail_Commande> detailCommandes);
    Detail_Commande selectDetail_CommandeByIDwithGet(long idDetailCommande);
    Detail_Commande selectDetail_CommandeByIDwithOrElse(long idDetailCommande);
    List<Detail_Commande> selectAllDetail_Commandes();
    void deleteDetail_Commande(Detail_Commande detail_commande);
    void deleteAllDetail_Commande();
    void deleteDetail_CommandeByID(long idDetailCommande);
    long countingDetail_Commandes();
    boolean verifDetail_CommandeById(long idDetailCommande);
}
