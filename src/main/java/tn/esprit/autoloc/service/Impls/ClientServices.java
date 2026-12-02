package tn.esprit.autoloc.service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.service.IClient;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ClientServices implements IClient {
    private final IClientRepository iClientRepository;// bel final
    @Override
    public Client addClient(Client Client) {
        return iClientRepository.save(Client);
    }

    @Override
    public Client updateClient(Long id ,Client Client) {
        return iClientRepository.save(Client);
    }

    @Override
    public void deleteClient(Long id) {
        iClientRepository.deleteById(id);
    }

    @Override
    public Client getById(Long id) { //type de retour c pas un objet donc on va le convertir
        return iClientRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Client not found"));
    }

    @Override
    public List<Client> findAll() {
        return iClientRepository.findAll();
    }
}
