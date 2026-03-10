package edu.utvt.examen1.data.service;

import edu.utvt.examen1.data.entitis.Estudiante;
import java.util.List;
import java.util.Optional;

public interface EstudianteService {

    Estudiante save(Estudiante estudiante);

    Estudiante update(Estudiante estudiante, Long estudianteId);

    Optional<Estudiante> findById(Long estudianteId);

    List<Estudiante> findAll();

    void deleteById(Long estudianteId);
}