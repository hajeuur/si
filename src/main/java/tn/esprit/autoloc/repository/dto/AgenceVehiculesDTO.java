package tn.esprit.autoloc.repository.dto;

/**
 * Projection JPQL : une agence, son effectif déclaré, son nombre de véhicules
 * et son nombre réel d'employés.
 */
public record AgenceVehiculesDTO(Long idAgence, String nom, int effectif,
                                 Long nombreVehicules, Long nbEmployes) {

    public boolean effectifCoherent() {
        return nbEmployes != null && effectif == nbEmployes;
    }
}
