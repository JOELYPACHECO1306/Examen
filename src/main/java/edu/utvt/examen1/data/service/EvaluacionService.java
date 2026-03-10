package edu.utvt.examen1.data.service;

import edu.utvt.examen1.data.entitis.Evaluacion;
import java.util.List;
import java.util.Optional;

public interface EvaluacionService {

    Evaluacion save(Evaluacion evaluacion);

    Evaluacion update(Evaluacion evaluacion, Long evaluacionId);

    Optional<Evaluacion> findById(Long evaluacionId);

    List<Evaluacion> findAll();

    void deleteById(Long evaluacionId);
}