package tspw.tutorias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tspw.tutorias.model.Carrera;

@Repository
public interface CarreraRepository extends JpaRepository<Carrera, Integer> {
}