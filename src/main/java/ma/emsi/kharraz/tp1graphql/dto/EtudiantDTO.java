package ma.emsi.kharraz.tp1graphql.dto;

public record EtudiantDTO(
        String nom,
        String prenom,
        String genre,
        Long centreId
) {
}
