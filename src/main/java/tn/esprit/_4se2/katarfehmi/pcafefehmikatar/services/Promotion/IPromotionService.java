package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Promotion;

import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Promotion;

import java.util.List;

public interface IPromotionService {
    Promotion addPromotion(Promotion a);
    List<Promotion> savePromotion(List<Promotion> promotions);
    Promotion selectPromotionByIDwithGet(long idPromotion);
    Promotion selectPromotionByIDwithOrElse(long idPromotion);
    List<Promotion> selectAllPromotions();
    void deletePromotion(Promotion promotion);
    void deleteAllPromotione();
    void deletePromotionByID(long idPromotion);
    long countingPromotions();
    boolean verifPromotionById(long idPromotion);
}
