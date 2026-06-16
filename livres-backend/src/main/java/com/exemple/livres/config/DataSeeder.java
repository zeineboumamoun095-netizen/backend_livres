package com.exemple.livres.config;

import com.exemple.livres.model.Livre;
import com.exemple.livres.repository.LivreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @org.springframework.context.annotation.Bean
    public CommandLineRunner seedData(LivreRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Livre("Les Miserables", "Victor Hugo", "Roman", 1862));
                repository.save(new Livre("Le Petit Prince", "Antoine de Saint-Exupery", "Jeunesse", 1943));
                repository.save(new Livre("Les Fleurs du Mal", "Charles Baudelaire", "Poesie", 1857));
                repository.save(new Livre("1984", "George Orwell", "Science-fiction", 1949));
                repository.save(new Livre("Le Tour du Monde en 80 Jours", "Jules Verne", "Roman", 1873));
                repository.save(new Livre("Une breve histoire du temps", "Stephen Hawking", "Essai", 1988));
            }
        };
    }
}
