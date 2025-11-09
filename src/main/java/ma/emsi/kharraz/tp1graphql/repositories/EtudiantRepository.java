package ma.emsi.kharraz.tp1graphql.repositories;

import ma.emsi.kharraz.tp1graphql.dao.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}
