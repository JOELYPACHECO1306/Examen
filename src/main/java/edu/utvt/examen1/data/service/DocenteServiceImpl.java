package edu.utvt.examen1.data.service;

import edu.utvt.examen1.data.entitis.Docente;
import edu.utvt.examen1.data.entitis.repositories.DocenteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DocenteServiceImpl implements edu.utvt.examen1.data.services.DocenteService {

    private final DocenteRepository docenteRepository;

    public DocenteServiceImpl(DocenteRepository docenteRepository) {
        this.docenteRepository = docenteRepository;
    }

    @Override
    public Docente save(Docente docente) {
        return docenteRepository.save(docente);
    }

    @Override
    public Docente update(Docente docente, Long docenteId) {

        Optional<Docente> docenteEncontrado = docenteRepository.findById(docenteId);

        if(docenteEncontrado.isPresent()){
            Docente doc = docenteEncontrado.get();
            doc.setNombre(docente.getNombre());
            doc.setApellido(docente.getApellido());
            doc.setCorreo(docente.getCorreo());
            return docenteRepository.save(doc);
        }

        return null;
    }

    @Override
    public Optional<Docente> findById(Long docenteId) {
        return docenteRepository.findById(docenteId);
    }

    @Override
    public List<Docente> findAll() {
        return docenteRepository.findAll();
    }

    @Override
    public void deleteById(Long docenteId) {
        docenteRepository.deleteById(docenteId);
    }
}