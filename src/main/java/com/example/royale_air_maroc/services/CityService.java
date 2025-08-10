package com.example.royale_air_maroc.services;



import com.example.royale_air_maroc.dto.CityDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Interface pour le service de gestion des villes - 4 opérations principales
 */
public interface CityService {

    /**
     * Créer une nouvelle ville
     * @param cityDTO les données de la ville à créer
     * @return la ville créée
     */
    CityDTO createCity(CityDTO cityDTO);

    /**
     * Chercher toutes les villes actives
     * @return la liste de toutes les villes actives
     */
    List<CityDTO> getAllCities();

    /**
     * Chercher toutes les villes actives avec pagination
     * @param pageable informations de pagination
     * @return page de villes actives
     */
    Page<CityDTO> getAllCities(Pageable pageable);

    /**
     * Chercher une ville par son ID
     * @param id l'ID de la ville
     * @return la ville trouvée ou Optional.empty()
     */
    Optional<CityDTO> getCityById(Long id);

    /**
     * Chercher des villes par nom (avec pagination)
     * @param keyword mot-clé de recherche
     * @param pageable informations de pagination
     * @return page de villes correspondantes
     */
    Page<CityDTO> searchCitiesByName(String keyword, Pageable pageable);

    /**
     * Chercher des villes par pays
     * @param countryId l'ID du pays
     * @return la liste des villes du pays
     */
    List<CityDTO> getCitiesByCountryId(Long countryId);

    /**
     * Modifier une ville existante
     * @param id l'ID de la ville à modifier
     * @param cityDTO les nouvelles données de la ville
     * @return la ville modifiée
     */
    CityDTO updateCity(Long id, CityDTO cityDTO);

    /**
     * Supprimer une ville de la liste (suppression logique)
     * @param id l'ID de la ville à supprimer
     */
    void deleteCity(Long id);
}