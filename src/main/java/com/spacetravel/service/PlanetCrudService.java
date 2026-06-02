package com.spacetravel.service;

import com.spacetravel.entity.Planet;
import com.spacetravel.repository.PlanetRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PlanetCrudService {
    private final PlanetRepository planetRepository;

    public PlanetCrudService(PlanetRepository planetRepository) {
        this.planetRepository = planetRepository;
    }

    public Planet save(Planet planet) {
        if (planet.getId() == null || !planet.getId().matches("^[A-Z0-9]+$")) {
            throw new IllegalArgumentException("Planet ID must contain only uppercase letters and digits.");
        }
        if (planet.getName() == null || planet.getName().length() < 1 || planet.getName().length() > 500) {
            throw new IllegalArgumentException("Planet name must be between 1 and 500 characters.");
        }
        return planetRepository.save(planet);
    }

    public Optional<Planet> findById(String id) {
        return planetRepository.findById(id);
    }

    public List<Planet> findAll() {
        return planetRepository.findAll();
    }

    public void deleteById(String id) {
        planetRepository.deleteById(id);
    }
}