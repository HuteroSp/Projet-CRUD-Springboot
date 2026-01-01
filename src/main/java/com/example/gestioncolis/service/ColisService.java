package com.example.gestioncolis.service;

import com.example.gestioncolis.entities.Colis;
import com.example.gestioncolis.repository.ColisRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColisService {

    private final ColisRepository repository;

    public ColisService(ColisRepository repository) {
        this.repository = repository;
    }

    public List<Colis> findAll() {
        return repository.findAll();
    }

    public Colis save(Colis colis) {
        return repository.save(colis);
    }
}
