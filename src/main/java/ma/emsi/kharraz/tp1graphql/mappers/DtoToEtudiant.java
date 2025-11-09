package ma.emsi.kharraz.tp1graphql.mappers;

import ma.emsi.kharraz.tp1graphql.dao.Centre;
import ma.emsi.kharraz.tp1graphql.dao.Etudiant;
import ma.emsi.kharraz.tp1graphql.dto.EtudiantDTO;
import ma.emsi.kharraz.tp1graphql.enums.Genre;
import ma.emsi.kharraz.tp1graphql.repositories.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DtoToEtudiant {
    @Autowired
    private CentreRepository centreRepository;

    public Etudiant toEtudiant(EtudiantDTO dto) {
        Centre centre = centreRepository.findById(dto.centreId()).orElse(null);
        if (dto != null) {
            Etudiant etudiant = new Etudiant();
            etudiant.setNom(dto.nom());
            etudiant.setPrenom(dto.prenom());
            etudiant.setGenre(Genre.valueOf(dto.genre()));
            etudiant.setCentre(centre);
            return etudiant;
        }
        return null;
    }
}
