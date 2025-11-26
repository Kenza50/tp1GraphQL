package ma.emsi.kharraz.tp1graphql;

import ma.emsi.kharraz.tp1graphql.dao.Centre;
import ma.emsi.kharraz.tp1graphql.dao.Etudiant;
import ma.emsi.kharraz.tp1graphql.enums.Genre;
import ma.emsi.kharraz.tp1graphql.repositories.CentreRepository;
import ma.emsi.kharraz.tp1graphql.repositories.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Tp1GraphQlApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp1GraphQlApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CentreRepository centreRepository, EtudiantRepository etudiantRepository) {
        return args -> {
            Centre centre1 = Centre.builder().nom("Maarif").adresse("Biranzarane").build();
            centreRepository.save(centre1);
            Centre centre2 = Centre.builder().nom("Oranges").adresse("Oulfa").build();
            centreRepository.save(centre2);

            Etudiant et1 = Etudiant.builder().nom("Adnani").prenom("Brahim").genre(Genre.Homme).centre(centre1).build();
            etudiantRepository.save(et1);
            Etudiant et2 = Etudiant.builder().nom("Alami").prenom("Ilham").genre(Genre.Femme).centre(centre1).build();
            etudiantRepository.save(et2);
            Etudiant et3 = Etudiant.builder().nom("Fadli").prenom("Moad").genre(Genre.Homme).centre(centre2).build();
            etudiantRepository.save(et3);
            Etudiant et4 = Etudiant.builder().nom("Hamdani").prenom("Adil").genre(Genre.Homme).centre(centre2).build();
            etudiantRepository.save(et4);
        };
    }
}
