package edu.utvt.examen1;

import edu.utvt.examen1.data.entitis.*;
import edu.utvt.examen1.data.entitis.repositories.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

@SpringBootTest
class Examen1ApplicationTest {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private DocenteRepository docenteRepository;

    @Autowired
    private CuestionarioRepository cuestionarioRepository;

    @Autowired
    private EvaluacionRepository evaluacionRepository;

    @Test
    void crudTest() {

        // CREATE

        Estudiante estudiante = new Estudiante(
                "Jungkook",
                "Juarez",
                "2223105512",
                "jungkook@gmail.com"
        );
        estudianteRepository.save(estudiante);

        Docente docente = new Docente(
                "Carlos",
                "Ramirez",
                "carlos@utvt.edu.mx"
        );
        docenteRepository.save(docente);

        Cuestionario cuestionario = new Cuestionario(
                "5",
                "4",
                "3",
                "El profesor explica bien los temas."
        );
        cuestionarioRepository.save(cuestionario);

        Double puntajeFinal = (5.0 + 4.0 + 3.0) / 3;

        Evaluacion evaluacion = new Evaluacion(
                estudiante,
                docente,
                cuestionario,
                puntajeFinal
        );

        evaluacionRepository.save(evaluacion);


        // READ

        Optional<Evaluacion> evaluacionEncontrada =
                evaluacionRepository.findById(evaluacion.getId());

        evaluacionEncontrada.ifPresent(e ->
                System.out.println("Evaluación encontrada con puntaje: " + e.getPuntajeFinal())
        );


        // UPDATE

        estudiante.setNombre("Ariadna");
        estudianteRepository.save(estudiante);

        System.out.println("Nombre actualizado");


        // DELETE

        evaluacionRepository.deleteById(evaluacion.getId());

        System.out.println("Evaluación eliminada");

    }
}