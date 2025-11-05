package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Client;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Client;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.repositories.ClientRepository;

import java.util.List;

@Service
@AllArgsConstructor

public class ClientService implements IClientService {


    private ClientRepository clientRepository;

    @Override
    public Client addClient(Client c) {
        Client client = clientRepository.save(c);
        return client;
    }

    @Override
    public List<Client> saveClient(List<Client> clients) {
        List<Client> Listclients = clientRepository.saveAll(clients);
        return Listclients;
    }

    @Override
    public Client selectClienteByIDwithGet(long idClient) {
        Client client = clientRepository.findById(idClient).get();
        return client;
    }

    @Override
    public Client selectClientleByIDwithOrElse(long idClient) {
        Client clientTest = Client.builder().
                idClient(0L).nom("FOULEN").prenpm("BEN FOULEN").build();
        Client client = clientRepository.findById(clientTest.getIdClient()).get();
        return client;
    }

    @Override
    public List<Client> selectAllClients() {
        List<Client> clients = clientRepository.findAll();
        return clients;
    }

    @Override
    public void deleteClient(Client client) {
        clientRepository.delete(client);

    }

    @Override
    public void deleteAllClient() {
        clientRepository.deleteAll();

    }

    @Override
    public void deleteClientleByID(long idClient) {
        clientRepository.deleteById(idClient);

    }

    @Override
    public long countingClients() {
        clientRepository.count();
        return 0;
    }

    @Override
    public boolean verifClientById(long idClient) {
        clientRepository.existsById(idClient);
        return false;
    }
}
