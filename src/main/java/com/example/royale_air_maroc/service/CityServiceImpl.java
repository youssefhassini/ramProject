package com.example.royale_air_maroc.service;

import com.example.royale_air_maroc.domain.entity.City;
import com.example.royale_air_maroc.dto.CityDTO;
import com.example.royale_air_maroc.repository.CityRepository;
import com.example.royale_air_maroc.services.CityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implémentation du service de gestion des villes
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;

    @Override
    public CityDTO createCity(CityDTO cityDTO) {
        log.info("Création d'une nouvelle ville: {}", cityDTO.getName());

        // Vérifier si une ville avec le même nom existe déjà
        if (cityRepository.existsByNameIgnoreCaseAndActive(cityDTO.getName())) {
            throw new IllegalArgumentException("Une ville avec ce nom existe déjà: " + cityDTO.getName());
        }

        // Vérifier si une ville avec le même code existe déjà (si le code est fourni)
        if (cityDTO.getCode() != null && cityRepository.existsByCodeAndActive(cityDTO.getCode())) {
            throw new IllegalArgumentException("Une ville avec ce code existe déjà: " + cityDTO.getCode());
        }

        City city = convertToEntity(cityDTO);
        city.setCreatedAt(LocalDateTime.now());
        city.setIsDeleted(false);

        City savedCity = cityRepository.save(city);
        log.info("Ville créée avec succès avec l'ID: {}", savedCity.getId());

        return convertToDTO(savedCity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CityDTO> getAllCities() {
        log.info("Récupération de toutes les villes actives");

        List<City> cities = cityRepository.findAllActive();
        return cities.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CityDTO> getAllCities(Pageable pageable) {
        log.info("Récupération de toutes les villes actives avec pagination: page {}, taille {}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<City> cities = cityRepository.findAllActive(pageable);
        return cities.map(this::convertToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CityDTO> getCityById(Long id) {
        log.info("Recherche de la ville avec l'ID: {}", id);

        if (id == null) {
            log.warn("ID de ville null fourni");
            return Optional.empty();
        }

        return cityRepository.findByIdWithCountry(id)
                .map(this::convertToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CityDTO> searchCitiesByName(String keyword, Pageable pageable) {
        log.info("Recherche de villes par nom avec le mot-clé: '{}', page {}, taille {}",
                keyword, pageable.getPageNumber(), pageable.getPageSize());

        if (keyword == null || keyword.trim().isEmpty()) {
            log.warn("Mot-clé de recherche vide, retour de toutes les villes");
            return getAllCities(pageable);
        }

        Page<City> cities = cityRepository.findByNameContainingIgnoreCaseAndActive(keyword.trim(), pageable);
        return cities.map(this::convertToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CityDTO> getCitiesByCountryId(Long countryId) {
        log.info("Récupération des villes pour le pays avec l'ID: {}", countryId);

        if (countryId == null) {
            log.warn("ID de pays null fourni");
            return List.of();
        }

        List<City> cities = cityRepository.findByCountryIdAndActive(countryId);
        return cities.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CityDTO updateCity(Long id, CityDTO cityDTO) {
        log.info("Mise à jour de la ville avec l'ID: {}", id);

        if (id == null) {
            throw new IllegalArgumentException("L'ID de la ville ne peut pas être null");
        }

        City existingCity = cityRepository.findByIdWithCountry(id)
                .orElseThrow(() -> new IllegalArgumentException("Ville non trouvée avec l'ID: " + id));

        // Vérifier si une autre ville avec le même nom existe déjà
        if (!existingCity.getName().equalsIgnoreCase(cityDTO.getName()) &&
                cityRepository.existsByNameIgnoreCaseAndActive(cityDTO.getName())) {
            throw new IllegalArgumentException("Une autre ville avec ce nom existe déjà: " + cityDTO.getName());
        }

        // Vérifier si une autre ville avec le même code existe déjà
        if (cityDTO.getCode() != null &&
                !cityDTO.getCode().equals(existingCity.getCode()) &&
                cityRepository.existsByCodeAndActive(cityDTO.getCode())) {
            throw new IllegalArgumentException("Une autre ville avec ce code existe déjà: " + cityDTO.getCode());
        }

        // Mettre à jour les champs
        existingCity.setName(cityDTO.getName());
        existingCity.setCode(cityDTO.getCode());
        existingCity.setUpdatedAt(LocalDateTime.now());

        // Note: La relation avec le pays doit être gérée séparément si nécessaire

        City updatedCity = cityRepository.save(existingCity);
        log.info("Ville mise à jour avec succès: {}", updatedCity.getId());

        return convertToDTO(updatedCity);
    }

    @Override
    public void deleteCity(Long id) {
        log.info("Suppression logique de la ville avec l'ID: {}", id);

        if (id == null) {
            throw new IllegalArgumentException("L'ID de la ville ne peut pas être null");
        }

        City city = cityRepository.findByIdWithCountry(id)
                .orElseThrow(() -> new IllegalArgumentException("Ville non trouvée avec l'ID: " + id));

        city.setIsDeleted(true);
        city.setDeletedAt(LocalDateTime.now());

        cityRepository.save(city);
        log.info("Ville supprimée logiquement avec succès: {}", id);
    }

    /**
     * Convertit une entité City en CityDTO
     */
    private CityDTO convertToDTO(City city) {
        if (city == null) {
            return null;
        }

        CityDTO dto = new CityDTO();
        dto.setName(city.getName());
        dto.setCode(city.getCode());
        dto.setCreatedAt(city.getCreatedAt());
        dto.setUpdatedAt(city.getUpdatedAt());

        // Mapper les informations du pays si disponibles
        if (city.getCountry() != null) {
            dto.setCountryId(city.getCountry().getId());
            dto.setCountryName(city.getCountry().getName());
        }

        return dto;
    }

    /**
     * Convertit un CityDTO en entité City
     */
    private City convertToEntity(CityDTO cityDTO) {
        if (cityDTO == null) {
            return null;
        }

        City city = new City();
        city.setName(cityDTO.getName());
        city.setCode(cityDTO.getCode());

        // Note: La relation avec le pays doit être résolue séparément
        // car nous avons besoin de récupérer l'entité Country depuis la base de données

        return city;
    }
}