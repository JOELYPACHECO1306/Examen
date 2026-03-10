package edu.utvt.examen1.data.services;

import edu.utvt.examen1.data.entitis.Cuestionario;
import edu.utvt.examen1.data.entitis.Evaluacion;
import edu.utvt.examen1.data.entitis.repositories.EvaluacionRepository;
import edu.utvt.examen1.data.service.EvaluacionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EvaluacionServiceImpl implements EvaluacionService {

    private final EvaluacionRepository evaluacionRepository;

    public EvaluacionServiceImpl(EvaluacionRepository evaluacionRepository) {
        this.evaluacionRepository = evaluacionRepository;
    }

    @Override
    public Evaluacion save(Evaluacion evaluacion) {

        Cuestionario cuestionario = evaluacion.getCuestionario();

        Double p1 = Double.parseDouble(cuestionario.getPregunta1());
        Double p2 = Double.parseDouble(cuestionario.getPregunta2());
        Double p3 = Double.parseDouble(cuestionario.getPregunta3());

        Double puntajeFinal = (p1 + p2 + p3) / 3;

        evaluacion.setPuntajeFinal(puntajeFinal);

        return evaluacionRepository.save(evaluacion);
    }

    @Override
    public Evaluacion update(Evaluacion evaluacion, Long evaluacionId) {

        Optional<Evaluacion> evaluacionEncontrada =
                evaluacionRepository.findById(evaluacionId);

        if(evaluacionEncontrada.isPresent()){
            Evaluacion e = evaluacionEncontrada.get();
            e.setEstudiante(evaluacion.getEstudiante());
            e.setDocente(evaluacion.getDocente());
            e.setCuestionario(evaluacion.getCuestionario());
            return evaluacionRepository.save(e);
        }

        return null;
    }

    @Override
    public Optional<Evaluacion> findById(Long evaluacionId) {
        return evaluacionRepository.findById(evaluacionId);
    }

    @Override
    public List<Evaluacion> findAll() {
        return evaluacionRepository.findAll();
    }

    @Override
    public void deleteById(Long evaluacionId) {
        evaluacionRepository.deleteById(evaluacionId);
    }
}