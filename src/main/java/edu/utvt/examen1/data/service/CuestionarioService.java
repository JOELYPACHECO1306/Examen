package edu.utvt.examen1.data.service;

import edu.utvt.examen1.data.entitis.Cuestionario;
import java.util.List;
import java.util.Optional;

public interface CuestionarioService {

    Cuestionario save(Cuestionario cuestionario);

    Cuestionario update(Cuestionario cuestionario, Long cuestionarioId);

    Optional<Cuestionario> findById(Long cuestionarioId);

    List<Cuestionario> findAll();

    void deleteById(Long cuestionarioId);
}