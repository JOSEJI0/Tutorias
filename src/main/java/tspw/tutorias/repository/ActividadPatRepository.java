package tspw.tutorias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tspw.tutorias.model.ActividadPat;

import java.util.List;

@Repository
public interface ActividadPatRepository extends JpaRepository<ActividadPat, Integer> {
    // Método para buscar todas las actividades que pertenecen a un PAT específico
    List<ActividadPat> findByPat_IdPatOrderBySemanaProgramadaAsc(Integer idPat);
}