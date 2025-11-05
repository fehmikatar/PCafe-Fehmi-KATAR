package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Promotion;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Promotion;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories.PromotionRepository;

import java.util.List;

@Service
@AllArgsConstructor

public class PromotionService implements IPromotionService {

    private PromotionRepository promotionRepository;

    @Override
    public Promotion addPromotion(Promotion a) {
        Promotion promotion = promotionRepository.save(a);
        return promotion;
    }

    @Override
    public List<Promotion> savePromotion(List<Promotion> promotions) {
        List<Promotion> Listpromotions = promotionRepository.saveAll(promotions);
        return Listpromotions;
    }

    @Override
    public Promotion selectPromotionByIDwithGet(long idPromotion) {
        Promotion promotion = promotionRepository.findById(idPromotion).get();
        return null;
    }

    @Override
    public Promotion selectPromotionByIDwithOrElse(long idPromotion) {
        Promotion promotionTest = Promotion.builder().
                idPromotion(0L).build();
        Promotion promotion = promotionRepository.findById(idPromotion).orElse(promotionTest);
        return promotion;
    }

    @Override
    public List<Promotion> selectAllPromotions() {
        List<Promotion> promotions = promotionRepository.findAll();
        return promotions;
    }

    @Override
    public void deletePromotion(Promotion promotion) {
        promotionRepository.delete(promotion);

    }

    @Override
    public void deleteAllPromotione() {
        promotionRepository.deleteAll();

    }

    @Override
    public void deletePromotionByID(long idPromotion) {
        promotionRepository.deleteById(idPromotion);

    }

    @Override
    public long countingPromotions() {
        promotionRepository.count();
        return 0;
    }

    @Override
    public boolean verifPromotionById(long idPromotion) {
        promotionRepository.existsById(idPromotion);
        return false;
    }
}
