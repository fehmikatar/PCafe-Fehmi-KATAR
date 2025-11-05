package tn.esprit._4se2.katarfehmi.pcafefehmikatar.restcontrollers;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Client;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.CarteFidelite.CarteFideliteService;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Client.IClientService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("Client")
@Tag(name="Clients",description="Gestion du profil client et fidélité")
public class ClientRestController {

    private final CarteFideliteService carteFideliteService;
    private IClientService clientService;


    @GetMapping("getAllClient")
    public List<Client> getAll(){
        return clientService.selectAllClients();
    }

    @PostMapping("addClient")
    public Client add(@RequestBody Client c){
        return clientService.addClient(c);
    }

    @GetMapping("selectByID")
    public Client findByID(@RequestParam long idClient){
        return clientService.selectClientleByIDwithOrElse(idClient);
    }

    @GetMapping("selectByID2/{id}")
    public Client findByID2(@PathVariable long idClient){
        return clientService.selectClientleByIDwithOrElse(idClient);
    }

    @PostMapping("selectall")
    public List<Client> selectAll(){
        return clientService.selectAllClients();
    }

    @DeleteMapping("deleteClient")
    public void delete(@RequestBody Client c){
        clientService.deleteClient(c);
    }

    @DeleteMapping("deleteAll")
    public void deleteAll(){
        clientService.deleteAllClient();
    }

    @DeleteMapping("deleteByID")
    public void deleteByID(@RequestParam long idClient){
        clientService.deleteClientleByID(idClient);
    }

    @GetMapping("count")
    public long count(){
        return carteFideliteService.countingCarteFidelite();
    }

    @GetMapping("verifyCarteFidelite")
    public boolean verifyCarteFidelite(@RequestParam long idClient){
        return carteFideliteService.verifCarteFideliteById(idClient);
    }

}
