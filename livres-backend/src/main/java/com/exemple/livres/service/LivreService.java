package com.exemple.livres.service;

import com.exemple.livres.model.Livre;
import com.exemple.livres.repository.LivreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivreService {

    private final LivreRepository livreRepository;

    @Autowired
    public LivreService(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    public List<Livre> getAllLivres() {
        return livreRepository.findAll();
    }

    public Optional<Livre> getLivreById(Long id) {
        return livreRepository.findById(id);
    }

    public Livre createLivre(Livre livre) {
        return livreRepository.save(livre);
    }

    public Optional<Livre> updateLivre(Long id, Livre details) {
        return livreRepository.findById(id).map(livre -> {
            livre.setTitre(details.getTitre());
            livre.setAuteur(details.getAuteur());
            livre.setCategorie(details.getCategorie());
            livre.setAnnee(details.getAnnee());
            return livreRepository.save(livre);
        });
    }

    public boolean deleteLivre(Long id) {
        if (livreRepository.existsById(id)) {
            livreRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Livre> searchLivres(String query) {
        return livreRepository.findByTitreContainingIgnoreCaseOrAuteurContainingIgnoreCase(query, query);
    }

    public List<Livre> getLivresByCategorie(String categorie) {
        return livreRepository.findByCategorieIgnoreCase(categorie);
    }
}
