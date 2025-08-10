package com.example.royale_air_maroc.services;

import com.example.royale_air_maroc.dto.AirportDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Interface pour le service de gestion des aéroports - 4 opérations principales
 */
public interface AirportService {

    /**
     * Créer un nouvel aéroport
     * @param airportDTO les données de l'aéroport à créer
     * @return l'aéroport créé
     */
    AirportDTO createAirport(AirportDTO airportDTO);

    /**
     * Chercher tous les aéroports actifs
     * @return la liste de tous les aéroports actifs
     */
    List<AirportDTO> getAllAirports();

    /**
     * Chercher tous les aéroports actifs avec pagination
     * @param pageable informations de pagination
     * @return page d'aéroports actifs
     */
    Page<AirportDTO> getAllAirports(Pageable pageable);

    /**
     * Chercher un aéroport par son ID
     * @param id l'ID de l'aéroport
     * @return l'aéroport trouvé ou Optional.empty()
     */
    Optional<AirportDTO> getAirportById(Long id);

    /**
     * Chercher des aéroports par nom (avec pagination)
     * @param keyword mot-clé de recherche
     * @param pageable informations de pagination
     * @return page d'aéroports correspondants
     */
    Page<AirportDTO> searchAirportsByName(String keyword, Pageable pageable);

    /**
     * Modifier un aéroport existant
     * @param id l'ID de l'aéroport à modifier
     * @param airportDTO les nouvelles données de l'aéroport
     * @return l'aéroport modifié
     */
    AirportDTO updateAirport(Long id, AirportDTO airportDTO);

    /**
     * Supprimer un aéroport de la liste (suppression logique)
     * @param id l'ID de l'aéroport à supprimer
     */
    void deleteAirport(Long id);
}