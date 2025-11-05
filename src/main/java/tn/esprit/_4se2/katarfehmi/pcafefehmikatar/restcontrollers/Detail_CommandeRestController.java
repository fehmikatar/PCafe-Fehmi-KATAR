package tn.esprit._4se2.katarfehmi.pcafefehmikatar.restcontrollers;


import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Detail_Commande;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Detail_Commande.IDetail_Commande;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("Detail_Commande")
@Tag(name="Détail Commandes",description="Gestion des détails du commandes ")
public class Detail_CommandeRestController {

    private IDetail_Commande detail_commandeService;

    @GetMapping("getAllDetail")
    public List<Detail_Commande> getAllDetail(){
        return detail_commandeService.selectAllDetail_Commandes();
    }

    @PostMapping("addDetail_Commande")
    public Detail_Commande add(@RequestBody Detail_Commande d){
        return detail_commandeService.addDetail_Commande(d);
    }

    @GetMapping("selectByID")
    public Detail_Commande selectByID(@RequestParam long idDetailCommande){
        return detail_commandeService.selectDetail_CommandeByIDwithGet(idDetailCommande);
    }

    @GetMapping("selectByID2/{idDetailCommande}")
    public Detail_Commande selectByID2(@PathVariable long idDetailCommande){
        return detail_commandeService.selectDetail_CommandeByIDwithOrElse(idDetailCommande);
    }

    @PostMapping("saveDetail")
    public List<Detail_Commande> saveDetail(@RequestBody List<Detail_Commande> d){
        return detail_commandeService.saveDetail_Commande(d);
    }

    @GetMapping("selectall")
    public List<Detail_Commande> selectAll(){
        return detail_commandeService.selectAllDetail_Commandes();
    }

    @DeleteMapping("deleteDetail")
    public void delete(@RequestBody Detail_Commande d){
        detail_commandeService.deleteDetail_Commande(d);
    }

    @DeleteMapping("deleteAll")
    public void deleteAll(@RequestParam long idDetailCommande){
        detail_commandeService.deleteAllDetail_Commande();
    }

    @DeleteMapping("deleteByID")
    public void deleteByID(@RequestParam long idDetailCommande){
        detail_commandeService.deleteDetail_CommandeByID(idDetailCommande);
    }

    @GetMapping("count")
    public long count(){
        return detail_commandeService.countingDetail_Commandes();
    }

    @GetMapping("verifyDetail")
    public boolean verifyDetail(@RequestParam long idDetailCommande){
        return detail_commandeService.verifDetail_CommandeById(idDetailCommande);
    }
}
