package ma.emsi.kharraz.tp1graphql.services;

import ma.emsi.kharraz.tp1graphql.dao.Etudiant;
import ma.emsi.kharraz.tp1graphql.dto.EtudiantDTO;
import ma.emsi.kharraz.tp1graphql.mappers.DtoToEtudiant;
import ma.emsi.kharraz.tp1graphql.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService {
    @Autowired
    private DtoToEtudiant dtoToEtudiant;
    @Autowired
    private EtudiantRepository etudiantRepository;

    public List<Etudiant> getStudents() {
        return etudiantRepository.findAll();
    }

    public Etudiant getEtudiant(Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    public Etudiant addEtudiant(EtudiantDTO etudiantDTO) {
        Etudiant etudiant = dtoToEtudiant.toEtudiant(etudiantDTO);
        return etudiantRepository.save(etudiant);
    }

    public Etudiant updateEtudiant(Long id, EtudiantDTO etudiantDTO) {
        if (etudiantRepository.findById(id).isPresent()) {
            Etudiant etudiant = etudiantRepository.findById(id).get();
            Etudiant newEtudiant = dtoToEtudiant.toEtudiant(etudiantDTO);
            etudiant.setNom(newEtudiant.getNom());
            etudiant.setPrenom(newEtudiant.getPrenom());
            etudiant.setGenre(newEtudiant.getGenre());
            etudiant.setCentre(newEtudiant.getCentre());
            return etudiantRepository.save(etudiant);
        }
        return null;
    }

    public String deleteEtudiant(Long id) {
        if (etudiantRepository.findById(id).isPresent()) {
            etudiantRepository.deleteById(id);
            return String.format("l'étudiant %s est bien supprimé !", id);
        }
        return String.format("l'étudiant %s n'existe pas !", id);
    }
}
