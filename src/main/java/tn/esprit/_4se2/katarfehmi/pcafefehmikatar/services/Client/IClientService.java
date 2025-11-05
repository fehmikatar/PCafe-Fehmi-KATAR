package tn.esprit._4se2.katarfehmi.pcafefehmikatar.services.Client;

import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Client;

import java.util.List;

public interface IClientService {
    Client addClient(Client c);
    List<Client> saveClient(List<Client> clients);
    Client selectClienteByIDwithGet(long idClient);
    Client selectClientleByIDwithOrElse(long idClient);
    List<Client> selectAllClients();
    void deleteClient(Client client);
    void deleteAllClient();
    void deleteClientleByID(long idClient);
    long countingClients();
    boolean verifClientById(long idClient);
}
