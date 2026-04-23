package tspw.tutorias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tspw.tutorias.model.Carrera;
import tspw.tutorias.repository.CarreraRepository;

import java.util.List;

@Service
public class CarreraService {

    @Autowired
    private CarreraRepository carreraRepository;

    public List<Carrera> listarTodas() {
        return carreraRepository.findAll();
    }

    public Carrera obtenerPorId(Integer id) {
        return carreraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada"));
    }

    public void guardar(Carrera carrera) {
        carreraRepository.save(carrera);
    }

    public void eliminar(Integer id) {
        carreraRepository.deleteById(id);
    }
}