package com.springboot.varunp.expense_tracker.Service;

import com.springboot.varunp.expense_tracker.Models.Client;
import com.springboot.varunp.expense_tracker.Repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientServiceImpl {

    private final ClientRepository clientRepository;

    public ClientServiceImpl(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client createClient(String clientName) {
        Client newClient = new Client();
        newClient.setName(clientName);
        return clientRepository.save(newClient);
    }


    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    // --- NEW METHODS WE ADDED ---


    public Client getClientById(Long clientId) {
        // Find the client by its ID, or throw an exception if it's not found
        return clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + clientId));
    }

    public void updateClient(Client client) {
        // If the client object has an ID, JPA's save() performs an update/merge.
        clientRepository.save(client);
    }

    public void deleteClient(Long clientId) {
        // Because of our @OnDelete(action = CASCADE) in Expense.java,
        // the database will automatically delete all this client's expenses.
        clientRepository.deleteById(clientId);
    }
}