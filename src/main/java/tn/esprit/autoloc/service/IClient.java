package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;

import java.util.List;

public interface IClient {
    Client addClient(Client Client);
    Client updateClient(Long id ,Client Client);
    void deleteClient(Long id);
    Client getById(Long id);
    List<Client> findAll();
}
