package edu.utvt.examen1.data.service;

import edu.utvt.examen1.data.entitis.Estudiante;
import edu.utvt.examen1.data.entitis.repositories.EstudianteRepository;
import edu.utvt.examen1.data.service.EstudianteService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteServiceImpl(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    @Override
    public Estudiante save(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    @Override
    public Estudiante update(Estudiante estudiante, Long estudianteId) {
        Optional<Estudiante> estudianteEncontrado = estudianteRepository.findById(estudianteId);

        if(estudianteEncontrado.isPresent()){
            Estudiante est = estudianteEncontrado.get();
            est.setNombre(estudiante.getNombre());
            est.setApellido(estudiante.getApellido());
            est.setCorreo(estudiante.getCorreo());
            est.setMatricula(estudiante.getMatricula());
            return estudianteRepository.save(est);
        }

        return null;
    }

    @Override
    public Optional<Estudiante> findById(Long estudianteId) {
        return estudianteRepository.findById(estudianteId);
    }

    @Override
    public List<Estudiante> findAll() {
        return estudianteRepository.findAll();
    }

    @Override
    public void deleteById(Long estudianteId) {
        estudianteRepository.deleteById(estudianteId);
    }
}