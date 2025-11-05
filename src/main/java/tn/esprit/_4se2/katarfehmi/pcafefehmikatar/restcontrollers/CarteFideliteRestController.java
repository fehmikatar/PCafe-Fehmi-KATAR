package tn.esprit._4se2.katarfehmi.pcafefehmikatar.restcontrollers;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.CarteFidelite;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.CarteFidelite.ICarteFideliteService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("CarteFidelite")
@Tag(name="Carte Fidelite", description= "Opérations liées aux cartes de fidélité du café")


public class CarteFideliteRestController {
    private ICarteFideliteService carteFideliteService;

    @GetMapping("getAllCarteFidelite")
    public List<CarteFidelite> getAll(){
        return carteFideliteService.selectAllCarteFidelite();
    }

    @PostMapping("addCarteFidelite")
    public CarteFidelite add(@RequestBody CarteFidelite c){
        return carteFideliteService.addCarteFidelite(c);
    }

    @GetMapping("selectByID")
    public CarteFidelite findById(long idClientCarteFidelite){
        return carteFideliteService.selectCarteFideliteByIDwithOrElse(idClientCarteFidelite);
    }

    @GetMapping("selectByID/{id}")
    public CarteFidelite findByID2(@PathVariable long idClientCarteFidelite){
        return carteFideliteService.selectCarteFideliteByIDwithOrElse(idClientCarteFidelite);
    }

    @PostMapping("saveCarteFidelite")
    public List<CarteFidelite> save(@RequestBody List<CarteFidelite> carteFidelite){
        return carteFideliteService.saveCarteFidelites(carteFidelite);
    }

    @GetMapping("selectall")
    public List<CarteFidelite> selectAll(){
        return carteFideliteService.selectAllCarteFidelite();
    }

    @DeleteMapping("deleteCarteFidelite")
    public void delete(@RequestBody CarteFidelite c){
        carteFideliteService.deleteCarteFidelite(c);
    }

    @DeleteMapping("deleteByID")
    public void deletByID(@RequestParam long idClientCarteFidelite){
        carteFideliteService.deleteCarteFideliteByID(idClientCarteFidelite);
    }

    @GetMapping("verifCarteFidelite")
    public boolean verifCarteFidelite(@RequestParam long idClientCarteFidelite){
        return carteFideliteService.verifCarteFideliteById(idClientCarteFidelite);
    }
}
