package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Adresse;

import tn.esprit._4se2.katarfehmi.pcafefehmikatar.dto.AdresseRequest;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.dto.AdresseResponse;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Adresse;

import java.util.List;


public interface IAdresseService {
    AdresseResponse addAdresse(AdresseRequest a);
    List<Adresse> saveAdresses(List<Adresse> adresses);
    Adresse selectAdresseByIDwithGet(long id);
    Adresse selectAdresseByIDwithOrElse(long id);
    List<Adresse> selectAllAdresse();
    void deleteAdresse(Adresse a);
    void deleteAllAdresse();
    void deleteAdresseByID(long id);
    long countingAdresses();
    boolean verifAdresseById(long id);
}
