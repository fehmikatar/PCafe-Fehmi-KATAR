package tn.esprit._4se2.katarfehmi.pcafefehmikatar.restcontrollers;


import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Promotion;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Promotion.IPromotionService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("Promotion")
@Tag(name="Promotion",description="Gestion des promotions ")


public class PromotionRestController {

    private IPromotionService promotionService;

    @GetMapping("getAllPromotion")
    public List<Promotion> getAllPromotion(){
        return promotionService.selectAllPromotions();
    }

    @PostMapping("addPromotion")
    public Promotion add(@RequestBody Promotion p){
        return promotionService.addPromotion(p);
    }

    @GetMapping("selectByID")
    public Promotion selectByID(@RequestParam long idPromotion){
        return promotionService.selectPromotionByIDwithGet(idPromotion);
    }

    @GetMapping("selectByID2/{id}")
    public Promotion selectByID2(@PathVariable long idPromotion){
        return promotionService.selectPromotionByIDwithOrElse(idPromotion);
    }

    @PostMapping("savePromotion")
    public List<Promotion> savePromotion(@RequestBody List<Promotion> promotions){
        return promotionService.savePromotion(promotions);
    }

    @GetMapping("selectall")
    public List<Promotion> selectAll(){
        return promotionService.selectAllPromotions();
    }

    @DeleteMapping("deletePromotion")
    public void delete(@RequestBody Promotion p){
        promotionService.deletePromotion(p);
    }

    @DeleteMapping("deleteAll")
    public void deleteAll(){
        promotionService.deleteAllPromotione();
    }

    @DeleteMapping("deleteByID")
    public void deleteByID(@RequestParam long idPromotion){
        promotionService.deletePromotionByID(idPromotion);
    }

    @GetMapping("count")
    public long count(){
        return promotionService.countingPromotions();
    }

    @GetMapping("verifyPromotion")
    public boolean verifyPromotion(@RequestParam long idPromotion){
        return promotionService.verifPromotionById(idPromotion);
    }

}
