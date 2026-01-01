package com.example.gestioncolis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.gestioncolis.entities.Colis;
import com.example.gestioncolis.entities.Utilisateur;
import com.example.gestioncolis.entities.Ville;
import com.example.gestioncolis.repository.ColisRepository;
import com.example.gestioncolis.repository.UtilisateurRepository;
import com.example.gestioncolis.repository.VilleRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class AppController {

    @Autowired
    private UtilisateurRepository userRepo;

    @Autowired
    private VilleRepository villeRepo;

    @Autowired
    private ColisRepository colisRepo;

    // ================= USERS =================

    @PostMapping("/users")
    public Utilisateur createUser(@RequestBody Utilisateur u) {
        return userRepo.save(u);
    }

    @GetMapping("/users")
    public List<Utilisateur> getAllUsers() {
        return userRepo.findAll();
    }

    @GetMapping("/users/{id}")
    public Utilisateur getUserById(@PathVariable Long id) {
        return userRepo.findById(id).orElse(null);
    }

    @PutMapping("/users/{id}")
    public Utilisateur updateUser(@PathVariable Long id, @RequestBody Utilisateur u) {
        u.setId(id);
        return userRepo.save(u);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        userRepo.deleteById(id);
    }

    // ================= VILLES =================

    @PostMapping("/villes")
    public Ville createVille(@RequestBody Ville v) {
        return villeRepo.save(v);
    }

    @GetMapping("/villes")
    public List<Ville> getAllVilles() {
        return villeRepo.findAll();
    }
    @GetMapping("/villes/{id}")
    public Ville getVilleById(@PathVariable Long id) {
        return villeRepo.findById(id).orElse(null);}

    @DeleteMapping("/villes/{id}")
    public void deleteVille(@PathVariable Long id) {
        villeRepo.deleteById(id);
    }
    @PutMapping("/villes/{id}")
    public Ville updateVille(@PathVariable Long id, @RequestBody Ville c) {
        c.setId(id);
        return villeRepo.save(c);
    }

    // ================= COLIS =================

    @PostMapping("/colis")
    public Colis createColis(@RequestBody Colis c) {
        return colisRepo.save(c);
    }

    @GetMapping("/colis")
    public List<Colis> getAllColis() {
        return colisRepo.findAll();
    }

    @GetMapping("/colis/{id}")
    public Colis getColisById(@PathVariable Long id) {
        return colisRepo.findById(id).orElse(null);
    }

    @PutMapping("/colis/{id}")
    public Colis updateColis(@PathVariable Long id, @RequestBody Colis c) {
        c.setId(id);
        return colisRepo.save(c);
    }

    @DeleteMapping("/colis/{id}")
    public void deleteColis(@PathVariable Long id) {
        colisRepo.deleteById(id);
    }
}
