package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Commande;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Commande;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories.CommandeRepository;

import java.util.List;

@Service
@AllArgsConstructor

public class CommandeService implements ICommandeService {

    private CommandeRepository commandeRepository;

    @Override
    public Commande addCommande(Commande cd) {
        Commande commande = commandeRepository.save(cd);
        return commande;
    }

    @Override
    public List<Commande> saveCommande(List<Commande> commandes) {
        List<Commande> ListCommande = commandeRepository.saveAll(commandes);
        return ListCommande;
    }

    @Override
    public Commande selectCommandeByIDwithGet(long idCommande) {
        Commande commande = commandeRepository.findById(idCommande).get();
        return commande;
    }

    @Override
    public Commande selectCommandeByIDwithOrElse(long idCommande) {
        Commande commandeTest = Commande.builder().
                idCommande(0L).build();
        Commande commande = commandeRepository.findById(idCommande).orElse(commandeTest);
        return commande;
    }

    @Override
    public List<Commande> selectAllCommandes() {
        List<Commande> commandes = commandeRepository.findAll();
        return commandes;
    }

    @Override
    public void deleteCommande(Commande commande) {
        commandeRepository.delete(commande);

    }

    @Override
    public void deleteAllCommande() {
        commandeRepository.deleteAll();

    }

    @Override
    public void deleteCommandeByID(long idCommande) {
        commandeRepository.deleteById(idCommande);

    }

    @Override
    public long countingCommandes() {
        commandeRepository.count();
        return 0;
    }

    @Override
    public boolean verifCommandeById(long idCommande) {
        commandeRepository.existsById(idCommande);
        return false;
    }
}
