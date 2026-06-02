package com.spacetravel.service;

import com.spacetravel.entity.Client;
import com.spacetravel.repository.ClientRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClientCrudService {
    private final ClientRepository clientRepository;

    public ClientCrudService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client save(Client client) {
        if (client.getName() == null || client.getName().length() < 3 || client.getName().length() > 200) {
            throw new IllegalArgumentException("Client name must be between 3 and 200 characters.");
        }
        return clientRepository.save(client);
    }

    public Optional<Client> findById(Long id) {
        return clientRepository.findById(id);
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public void deleteById(Long id) {
        clientRepository.deleteById(id);
    }
}