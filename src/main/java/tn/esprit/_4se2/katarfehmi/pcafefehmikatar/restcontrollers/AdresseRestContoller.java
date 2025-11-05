package tn.esprit._4se2.katarfehmi.pcafefehmikatar.restcontrollers;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.dto.AdresseRequest;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.dto.AdresseResponse;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Adresse;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Adresse.IAdresseService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("Adresse")
@Tag(name="Adresse", description= "Opérations liées aux adresses du café")

public class AdresseRestContoller {

    private IAdresseService adresseService;

    //POST @PostMapping,PUT @PutMapping,GET @GetMapping et DELETE @DeletMapping


    @GetMapping("getAllAdresse")
    public List<Adresse> getAll(){
        return adresseService.selectAllAdresse();
    }

    @PostMapping("addAdresse")
    public AdresseResponse add(@RequestBody AdresseRequest AdresseRequest) {
        return adresseService.addAdresse(AdresseRequest);
    }

    @GetMapping ("selectByID")
    public Adresse findByID(@RequestParam Long id){
        return adresseService.selectAdresseByIDwithGet(id);

    }

    @GetMapping ("selectByID2/{id}")
    public Adresse findByID2(@PathVariable Long id){
        return adresseService.selectAdresseByIDwithOrElse(id);

    }

    @PostMapping("saveAdresse")
    public List<Adresse> save(@RequestBody List<Adresse> adresses){
        return adresseService.saveAdresses(adresses);
    }

    @GetMapping("selectall")
    public List<Adresse> selectAll(){
        return adresseService.selectAllAdresse();
    }

    @DeleteMapping("deleteAdresse")
    public void delete(@RequestBody Adresse a){
        adresseService.deleteAdresse(a);
    }

    @DeleteMapping("deleteAll")
    public void deleteAll(){
         adresseService.deleteAllAdresse();
    }

    @DeleteMapping("deleteByID")
    public void deleteByID(@RequestParam Long id){
         adresseService.deleteAdresseByID(id);
    }

    @GetMapping("count")
    public long count(){
        return adresseService.countingAdresses();
    }

    @GetMapping("verifyAdresse")
    public boolean verifyAdresse(@RequestParam Long id){
        return adresseService.verifAdresseById(id);
    }


}
