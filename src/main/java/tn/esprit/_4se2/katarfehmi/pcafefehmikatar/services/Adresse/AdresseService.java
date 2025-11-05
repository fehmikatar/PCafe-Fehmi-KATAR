package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Adresse;


import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.dto.AdresseRequest;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.dto.AdresseResponse;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Adresse;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.mappers.AdresseMapper;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories.AdresseRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class AdresseService implements IAdresseService {

    private  AdresseRepository adresseRepository;
    private AdresseMapper mapper;


    @Override
    public AdresseResponse addAdresse(AdresseRequest a) {
        Adresse adresse = mapper.toEntity(a);
        adresse = adresseRepository.save(adresse);
        AdresseResponse ad = mapper.toDto(adresse);
        return ad;
    }

    @Override
    public List<Adresse> saveAdresses(List<Adresse> adresses) {
        List<Adresse> ListeAdresse = adresseRepository.saveAll(adresses);
        return ListeAdresse;
    }

    @Override
    public Adresse selectAdresseByIDwithGet(long id) {
        Adresse adresse = adresseRepository.findById(id).get();
        return adresse;
    }

    @Override
    public Adresse selectAdresseByIDwithOrElse(long id) {
       // Adresse adresseTest = new Adresse();
        //adresseTest.setID(0L);
      //  adresseTest.set
        Adresse adresseTest = Adresse.builder()
                .id(0L).rue("Fathiz").ville("Fathiz").codePostal(0000).build();

        Adresse adresse = adresseRepository.findById(id).orElse(adresseTest);
        return adresse;

    }

    @Override
    public List<Adresse> selectAllAdresse() {
        List <Adresse> adresses= adresseRepository.findAll();
        return adresses;
    }

    @Override
    public void deleteAdresse(Adresse a) {
        adresseRepository.delete(a);

    }

    @Override
    public void deleteAllAdresse() {
        adresseRepository.deleteAll();

    }

    @Override
    public void deleteAdresseByID(long id) {
        adresseRepository.deleteById(id);

    }

    @Override
    public long countingAdresses() {
        adresseRepository.count();
        return 0;
    }

    @Override
    public boolean verifAdresseById(long id) {
        adresseRepository.existsById(id);
        return false;
    }
}
