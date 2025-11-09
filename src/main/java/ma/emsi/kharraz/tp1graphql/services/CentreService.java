package ma.emsi.kharraz.tp1graphql.services;

import ma.emsi.kharraz.tp1graphql.dao.Centre;
import ma.emsi.kharraz.tp1graphql.repositories.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CentreService {
    @Autowired
    private CentreRepository centreRepository;

    public List<Centre> centres() {
        return centreRepository.findAll();
    }

    public Centre getCentre(Long id) {
        return centreRepository.findById(id).orElse(null);
    }
}
