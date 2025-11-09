package ma.emsi.kharraz.tp1graphql.dto;

import java.util.List;

public record CentreDTO(
        String nom,
        String adresse,
        List<Long> listEtudiantsIds
) {
}
