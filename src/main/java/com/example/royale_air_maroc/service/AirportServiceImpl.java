package com.example.royale_air_maroc.service;

import com.example.royale_air_maroc.domain.entity.Airport;
import com.example.royale_air_maroc.domain.entity.City;
import com.example.royale_air_maroc.dto.AirportDTO;
import com.example.royale_air_maroc.mapper.AirportMapper;
import com.example.royale_air_maroc.repository.AirportRepository;
import com.example.royale_air_maroc.repository.CityRepository;
import com.example.royale_air_maroc.services.AirportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implémentation du service de gestion des aéroports - 4 opérations principales
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AirportServiceImpl implements AirportService {

    private final AirportRepository airportRepository;
    private final CityRepository cityRepository;
    private final AirportMapper airportMapper;

    /**
     * Créer un nouvel aéroport
     */
    @Override
    public AirportDTO createAirport(AirportDTO airportDTO) {
        log.info("Création d'un nouvel aéroport avec le code {} dans la ville {}",
                airportDTO.getAirportCode(), airportDTO.getCityDTO());

        // Validation des données obligatoires
        validateAirportDTO(airportDTO);

        // Vérifier si le code aéroport existe déjà
        if (airportRepository.findByAirportCodeIgnoreCase(airportDTO.getAirportCode()).size() > 1) {
            throw new IllegalStateException("Un aéroport avec le code '" + airportDTO.getAirportCode() + "' existe déjà");
        }

        // Chercher la ville par nom - Prendre la première si plusieurs résultats
        City city = cityRepository.findFirstByNameIgnoreCaseAndActive(airportDTO.getCityDTO())
                .orElseThrow(() -> new RuntimeException("Ville introuvable avec le nom: " + airportDTO.getCityDTO()));

        // Convertir DTO vers entité
        Airport airport = airportMapper.toEntity(airportDTO);
        airport.setCity(city);

        // Définir les valeurs par défaut
        if (airport.getIsDeleted() == null) {
            airport.setIsDeleted(false);
        }

        // Sauvegarder
        Airport savedAirport = airportRepository.save(airport);

        log.info("Aéroport créé avec succès avec l'ID: {}", savedAirport.getId());
        return airportMapper.toDTO(savedAirport);
    }

    /**
     * Chercher tous les aéroports actifs
     */
    @Override
    @Transactional(readOnly = true)
    public List<AirportDTO> getAllAirports() {
        log.info("Récupération de tous les aéroports actifs");

        List<Airport> airports = airportRepository.findAllActive();
        log.info("Nombre d'aéroports actifs trouvés: {}", airports.size());

        return airports.stream()
                .map(airportMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Chercher tous les aéroports actifs avec pagination
     */
    @Override
    @Transactional(readOnly = true)
    public Page<AirportDTO> getAllAirports(Pageable pageable) {
        log.info("Récupération des aéroports actifs avec pagination - Page: {}, Taille: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        // Récupérer tous les aéroports actifs
        List<AirportDTO> allActiveAirports = getAllAirports();

        // Appliquer la pagination manuellement
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), allActiveAirports.size());

        if (start > allActiveAirports.size()) {
            return new PageImpl<>(List.of(), pageable, allActiveAirports.size());
        }

        List<AirportDTO> pageContent = allActiveAirports.subList(start, end);
        log.info("Page récupérée avec {} éléments sur un total de {}", pageContent.size(), allActiveAirports.size());

        return new PageImpl<>(pageContent, pageable, allActiveAirports.size());
    }

    /**
     * Chercher un aéroport par son ID
     */
    @Override
    @Transactional(readOnly = true)
    public Optional<AirportDTO> getAirportById(Long id) {
        log.info("Recherche de l'aéroport avec l'ID: {}", id);

        if (id == null) {
            log.warn("ID de l'aéroport est null");
            return Optional.empty();
        }

        Optional<Airport> airportOpt = airportRepository.findActiveById(id);
        if (airportOpt.isPresent()) {
            log.info("Aéroport trouvé avec l'ID: {}", id);
            return Optional.of(airportMapper.toDTO(airportOpt.get()));
        } else {
            log.info("Aucun aéroport actif trouvé avec l'ID: {}", id);
            return Optional.empty();
        }
    }

    /**
     * Chercher des aéroports par nom (avec pagination)
     */
    @Override
    @Transactional(readOnly = true)
    public Page<AirportDTO> searchAirportsByName(String keyword, Pageable pageable) {
        log.info("Recherche d'aéroports avec le mot-clé: {}", keyword);

        if (keyword == null || keyword.trim().isEmpty()) {
            log.warn("Mot-clé de recherche vide, retour de tous les aéroports");
            return getAllAirports(pageable);
        }

        Page<Airport> airportsPage = airportRepository.findByNameContainingIgnoreCase(keyword.trim(), pageable);

        log.info("Nombre d'aéroports trouvés avec '{}': {}", keyword, airportsPage.getTotalElements());

        return airportsPage.map(airportMapper::toDTO);
    }

    /**
     * Modifier un aéroport existant
     */
    @Override
    public AirportDTO updateAirport(Long id, AirportDTO airportDTO) {
        log.info("Modification de l'aéroport avec l'ID: {}", id);

        // Récupérer l'aéroport existant
        Airport existingAirport = airportRepository.findActiveById(id)
                .orElseThrow(() -> new RuntimeException("Aéroport introuvable avec l'ID: " + id));

        // Validation des données
        validateAirportDTO(airportDTO);

        // Vérifier si le code aéroport n'est pas déjà utilisé par un autre aéroport
        if (!existingAirport.getAirportCode().equalsIgnoreCase(airportDTO.getAirportCode())) {
            if (airportRepository.existsByAirportCodeIgnoreCase(airportDTO.getAirportCode())) {
                throw new IllegalStateException("Un autre aéroport avec le code '" + airportDTO.getAirportCode() + "' existe déjà");
            }
        }

        // Mettre à jour les propriétés basiques
        existingAirport.setAirportCode(airportDTO.getAirportCode());
        existingAirport.setName(airportDTO.getName());

        // Mettre à jour la ville si elle a changé
        if (!existingAirport.getCity().getName().equalsIgnoreCase(airportDTO.getCityDTO())) {
            City newCity = cityRepository.findFirstByNameIgnoreCaseAndActive(airportDTO.getCityDTO())
                    .orElseThrow(() -> new RuntimeException("Ville introuvable avec le nom: " + airportDTO.getCityDTO()));
            existingAirport.setCity(newCity);
        }

        if (airportDTO.getIsDeleted() != null) {
            existingAirport.setIsDeleted(airportDTO.getIsDeleted());
        }

        // Sauvegarder
        Airport updatedAirport = airportRepository.save(existingAirport);

        log.info("Aéroport modifié avec succès avec l'ID: {}", updatedAirport.getId());
        return airportMapper.toDTO(updatedAirport);
    }

    /**
     * Supprimer un aéroport de la liste (suppression logique)
     */
    @Override
    public void deleteAirport(Long id) {
        log.info("Suppression logique de l'aéroport avec l'ID: {}", id);

        Airport airport = airportRepository.findActiveById(id)
                .orElseThrow(() -> new RuntimeException("Aéroport introuvable avec l'ID: " + id));

        // Marquer comme supprimé (suppression logique)
        airport.setIsDeleted(true);
        airportRepository.save(airport);

        log.info("Aéroport supprimé logiquement avec succès avec l'ID: {}", id);
    }

    // ================================
    // MÉTHODES PRIVÉES UTILITAIRES
    // ================================

    /**
     * Valide les données d'un DTO Airport
     */
    private void validateAirportDTO(AirportDTO airportDTO) {
        if (airportDTO == null) {
            throw new IllegalArgumentException("Les données de l'aéroport ne peuvent pas être null");
        }

        if (airportDTO.getAirportCode() == null || airportDTO.getAirportCode().trim().isEmpty()) {
            throw new IllegalArgumentException("Le code aéroport est obligatoire");
        }

        if (airportDTO.getName() == null || airportDTO.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de l'aéroport est obligatoire");
        }

        if (airportDTO.getCityDTO() == null || airportDTO.getCityDTO().trim().isEmpty()) {
            throw new IllegalArgumentException("La ville est obligatoire");
        }

        // Validation du format du code aéroport (généralement 3 lettres)
        if (airportDTO.getAirportCode().length() != 3) {
            throw new IllegalArgumentException("Le code aéroport doit contenir exactement 3 caractères");
        }
    }
}