package com.spacetravel.service;

import com.spacetravel.entity.Ticket;
import com.spacetravel.repository.ClientRepository;
import com.spacetravel.repository.PlanetRepository;
import com.spacetravel.repository.TicketRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TicketCrudService {
    private final TicketRepository ticketRepository;
    private final ClientRepository clientRepository;
    private final PlanetRepository planetRepository;

    public TicketCrudService(TicketRepository ticketRepository, ClientRepository clientRepository, PlanetRepository planetRepository) {
        this.ticketRepository = ticketRepository;
        this.clientRepository = clientRepository;
        this.planetRepository = planetRepository;
    }

    public Ticket save(Ticket ticket) {
        if (ticket.getClient() == null || ticket.getClient().getId() == null) {
            throw new IllegalArgumentException("Ticket must be assigned to a client.");
        }
        if (!clientRepository.existsById(ticket.getClient().getId())) {
            throw new IllegalArgumentException("Client with ID " + ticket.getClient().getId() + " does not exist.");
        }

        if (ticket.getFromPlanet() == null || ticket.getFromPlanet().getId() == null) {
            throw new IllegalArgumentException("Ticket must have a starting planet.");
        }
        if (!planetRepository.existsById(ticket.getFromPlanet().getId())) {
            throw new IllegalArgumentException("Planet with ID " + ticket.getFromPlanet().getId() + " does not exist.");
        }

        if (ticket.getToPlanet() == null || ticket.getToPlanet().getId() == null) {
            throw new IllegalArgumentException("Ticket must have a destination planet.");
        }
        if (!planetRepository.existsById(ticket.getToPlanet().getId())) {
            throw new IllegalArgumentException("Planet with ID " + ticket.getToPlanet().getId() + " does not exist.");
        }

        return ticketRepository.save(ticket);
    }

    public Optional<Ticket> findById(Long id) {
        return ticketRepository.findById(id);
    }

    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    public void deleteById(Long id) {
        ticketRepository.deleteById(id);
    }
}