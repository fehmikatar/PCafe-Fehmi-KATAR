package tn.esprit._4se2.katarfehmi.pcafefehmikatar.restcontrollers;


import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Commande;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Commande.ICommandeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("Commande")
@Tag(name="Commandes" , description="Gestion des commandes ")
public class CommandeRestController {

    private ICommandeService commandeService;

    @GetMapping("getAllCommande")
    public List<Commande> getAllCommande(){
        return commandeService.selectAllCommandes();
    }

    @PostMapping("addComande")
    public Commande addCommande(@RequestBody Commande c){
        return commandeService.addCommande(c);
    }

    @GetMapping("selecteByID")
    public Commande selecteByID(@RequestParam long idCommande){
        return commandeService.selectCommandeByIDwithGet(idCommande);
    }

    @GetMapping("selectByID2/{idCommande}")
    public Commande findByID2(@PathVariable long idCommande){
        return commandeService.selectCommandeByIDwithOrElse(idCommande);
    }

    @PostMapping("saveCommande")
    public Commande saveCommande(@RequestBody Commande c){
        return commandeService.addCommande(c);
    }

    @GetMapping("selectall")
    public List<Commande> selectAll(){
        return commandeService.selectAllCommandes();
    }

    @DeleteMapping("deleteCommande")
    public void deleteCommande(@RequestBody Commande c){
        commandeService.deleteCommande(c);
    }

    @DeleteMapping("deletAll")
    public void deleteAllCommande(){
        commandeService.deleteAllCommande();
    }

    @DeleteMapping("deleteByID")
    public void deleteByID(@RequestParam long idCommande){
        commandeService.deleteCommandeByID(idCommande);
    }

    @GetMapping("count")
    public long count(){
        return commandeService.countingCommandes();
    }

    @GetMapping("verifyCommande")
    public boolean verifyCommande(@RequestParam long idCommande){
        return commandeService.verifCommandeById(idCommande);
    }

}
