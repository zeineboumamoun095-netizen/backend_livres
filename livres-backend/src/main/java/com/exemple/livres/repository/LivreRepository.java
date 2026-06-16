package com.exemple.livres.repository;

import com.exemple.livres.model.Livre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivreRepository extends JpaRepository<Livre, Long> {

    // Recherche par titre OU auteur (insensible a la casse)
    List<Livre> findByTitreContainingIgnoreCaseOrAuteurContainingIgnoreCase(String titre, String auteur);

    // Filtrer par categorie
    List<Livre> findByCategorieIgnoreCase(String categorie);
}
