package com.exemple.livres.controller;

import com.exemple.livres.model.Livre;
import com.exemple.livres.service.LivreService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final LivreService livreService;

    @Autowired
    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    // GET /api/livres            -> liste tous les livres
    // GET /api/livres?search=xxx -> recherche par titre/auteur
    // GET /api/livres?categorie=Roman -> filtre par categorie
    @GetMapping
    public List<Livre> getAllLivres(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String categorie) {

        if (search != null && !search.isBlank()) {
            return livreService.searchLivres(search);
        }
        if (categorie != null && !categorie.isBlank()) {
            return livreService.getLivresByCategorie(categorie);
        }
        return livreService.getAllLivres();
    }

    // GET /api/livres/{id} -> un livre precis
    @GetMapping("/{id}")
    public ResponseEntity<Livre> getLivreById(@PathVariable Long id) {
        return livreService.getLivreById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/livres -> ajouter un livre
    @PostMapping
    public ResponseEntity<Livre> createLivre(@Valid @RequestBody Livre livre) {
        Livre saved = livreService.createLivre(livre);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/livres/{id} -> modifier un livre
    @PutMapping("/{id}")
    public ResponseEntity<Livre> updateLivre(@PathVariable Long id, @Valid @RequestBody Livre livre) {
        return livreService.updateLivre(id, livre)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/livres/{id} -> supprimer un livre
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivre(@PathVariable Long id) {
        if (livreService.deleteLivre(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
