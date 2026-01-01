package com.example.gestioncolis.repository;

import com.example.gestioncolis.entities.Colis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColisRepository extends JpaRepository<Colis, Long> {}
