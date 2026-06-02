package com.spacetravel;

import com.spacetravel.entity.Client;
import com.spacetravel.entity.Planet;
import com.spacetravel.entity.Ticket;
import com.spacetravel.service.ClientCrudService;
import com.spacetravel.service.PlanetCrudService;
import com.spacetravel.service.TicketCrudService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpaceTravelApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpaceTravelApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(ClientCrudService clientService,
                                  PlanetCrudService planetService,
                                  TicketCrudService ticketService) {
        return args -> {
            System.out.println("\n--- ТЕСТУВАННЯ CRUD СЕРВІСІВ ---");

            Client newClient = new Client();
            newClient.setName("Starlord");
            newClient = clientService.save(newClient);
            System.out.println("Створено нового клієнта: " + newClient);

            Planet newPlanet = new Planet();
            newPlanet.setId("NEPTUNE");
            newPlanet.setName("Neptune");
            newPlanet = planetService.save(newPlanet);
            System.out.println("Створено нову планету: " + newPlanet);

            Ticket ticket = new Ticket();
            ticket.setClient(newClient);
            ticket.setFromPlanet(planetService.findById("EARTH").orElseThrow());
            ticket.setToPlanet(newPlanet);

            Ticket savedTicket = ticketService.save(ticket);
            System.out.println("Успішно заброньовано квиток з ID: " + savedTicket.getId());

            System.out.println("\n--- Тест валідації неіснуючого клієнта ---");
            try {
                Client fakeClient = new Client();
                fakeClient.setId(999L);

                Ticket badTicket = new Ticket();
                badTicket.setClient(fakeClient);
                badTicket.setFromPlanet(planetService.findById("EARTH").orElseThrow());
                badTicket.setToPlanet(newPlanet);

                ticketService.save(badTicket);
            } catch (IllegalArgumentException e) {
                System.out.println("Валідація спрацювала успішно: " + e.getMessage());
            }

            System.out.println("\n--- Тест валідації неіснуючої планети ---");
            try {
                Planet fakePlanet = new Planet();
                fakePlanet.setId("PLUTO");

                Ticket badTicket = new Ticket();
                badTicket.setClient(newClient);
                badTicket.setFromPlanet(fakePlanet);
                badTicket.setToPlanet(newPlanet);

                ticketService.save(badTicket);
            } catch (IllegalArgumentException e) {
                System.out.println("Валідація спрацювала успішно: " + e.getMessage());
            }

            System.out.println("\n--- ВСІ ТЕСТИ ПРОЙДЕНО ---");
        };
    }
}