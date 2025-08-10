package com.example.royale_air_maroc.repository;

import com.example.royale_air_maroc.domain.entity.Badge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BadgeRepository extends JpaRepository<Badge, Long> {

    /**
     * Trouve tous les badges actifs (non supprimés)
     */
    @Query("SELECT b FROM Badge b WHERE b.isDeleted = false OR b.isDeleted IS NULL")
    List<Badge> findAllActive();

    /**
     * Trouve un badge actif par ID
     */
    @Query("SELECT b FROM Badge b WHERE b.id = :id AND (b.isDeleted = false OR b.isDeleted IS NULL)")
    Optional<Badge> findActiveById(@Param("id") Long id);

    /**
     * Trouve les badges par employé (actifs uniquement)
     */
    @Query("SELECT b FROM Badge b WHERE b.employee.id = :employeeId AND (b.isDeleted = false OR b.isDeleted IS NULL)")
    List<Badge> findActiveByEmployeeId(@Param("employeeId") Long employeeId);

    /**
     * Trouve les badges par entreprise (actifs uniquement)
     */
    @Query("SELECT b FROM Badge b WHERE b.company.id = :companyId AND (b.isDeleted = false OR b.isDeleted IS NULL)")
    List<Badge> findActiveByCompanyId(@Param("companyId") Long companyId);

    /**
     * Trouve les badges par employé et entreprise (actifs uniquement)
     */
    @Query("SELECT b FROM Badge b WHERE b.employee.id = :employeeId AND b.company.id = :companyId AND (b.isDeleted = false OR b.isDeleted IS NULL)")
    List<Badge> findActiveByEmployeeIdAndCompanyId(@Param("employeeId") Long employeeId, @Param("companyId") Long companyId);

    /**
     * Trouve les badges expirés (actifs mais avec endDate dépassée)
     */
    @Query("SELECT b FROM Badge b WHERE (b.isDeleted = false OR b.isDeleted IS NULL) " +
            "AND b.endDate IS NOT NULL AND b.endDate < :currentDate")
    List<Badge> findExpiredBadges(@Param("currentDate") LocalDateTime currentDate);

    /**
     * Trouve les badges valides à une date donnée
     */
    @Query("SELECT b FROM Badge b WHERE (b.isDeleted = false OR b.isDeleted IS NULL) " +
            "AND b.startDate <= :date " +
            "AND (b.endDate IS NULL OR b.endDate >= :date)")
    List<Badge> findValidBadgesAtDate(@Param("date") LocalDateTime date);

    /**
     * Compte les badges actifs par employé
     */
    @Query("SELECT COUNT(b) FROM Badge b WHERE b.employee.id = :employeeId AND (b.isDeleted = false OR b.isDeleted IS NULL)")
    long countActiveByEmployeeId(@Param("employeeId") Long employeeId);

    /**
     * Compte les badges actifs par entreprise
     */
    @Query("SELECT COUNT(b) FROM Badge b WHERE b.company.id = :companyId AND (b.isDeleted = false OR b.isDeleted IS NULL)")
    long countActiveByCompanyId(@Param("companyId") Long companyId);

    /**
     * Vérifie si un badge existe pour un employé et une entreprise
     */
    @Query("SELECT COUNT(b) > 0 FROM Badge b WHERE b.employee.id = :employeeId AND b.company.id = :companyId AND (b.isDeleted = false OR b.isDeleted IS NULL)")
    boolean existsActiveByEmployeeIdAndCompanyId(@Param("employeeId") Long employeeId,
                                                 @Param("companyId") Long companyId);

    /**
     * Trouve les badges avec les détails employé et entreprise (pour éviter les N+1 queries)
     */
    @Query("SELECT b FROM Badge b " +
            "JOIN FETCH b.employee e " +
            "JOIN FETCH b.company c " +
            "WHERE (b.isDeleted = false OR b.isDeleted IS NULL)")
    List<Badge> findAllActiveWithDetails();

    /**
     * Trouve un badge avec ses détails par ID
     */
    @Query("SELECT b FROM Badge b " +
            "JOIN FETCH b.employee e " +
            "JOIN FETCH b.company c " +
            "WHERE b.id = :id AND (b.isDeleted = false OR b.isDeleted IS NULL)")
    Optional<Badge> findActiveByIdWithDetails(@Param("id") Long id);
}