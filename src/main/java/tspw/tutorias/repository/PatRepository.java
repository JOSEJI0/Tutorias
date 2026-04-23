package tspw.tutorias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tspw.tutorias.model.PatInstitucional;

@Repository
public interface PatRepository extends JpaRepository<PatInstitucional, Integer> {
}