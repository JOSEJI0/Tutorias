package tspw.tutorias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tspw.tutorias.model.PeriodoEscolar;

import java.util.Optional;

@Repository
public interface PeriodoEscolarRepository extends JpaRepository<PeriodoEscolar, Integer> {
    // Busca el periodo que esté marcado como activo (1)
    Optional<PeriodoEscolar> findByEstatusActivoTrue();
}