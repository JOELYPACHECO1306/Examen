package edu.utvt.examen1.data.services;

import edu.utvt.examen1.data.entitis.Docente;
import java.util.List;
import java.util.Optional;

public interface DocenteService {

    Docente save(Docente docente);

    Docente update(Docente docente, Long docenteId);

    Optional<Docente> findById(Long docenteId);

    List<Docente> findAll();

    void deleteById(Long docenteId);
}