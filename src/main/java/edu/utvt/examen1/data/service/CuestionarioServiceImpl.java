package edu.utvt.examen1.data.service;

import edu.utvt.examen1.data.entitis.Cuestionario;
import edu.utvt.examen1.data.entitis.repositories.CuestionarioRepository;
import edu.utvt.examen1.data.service.CuestionarioService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CuestionarioServiceImpl implements CuestionarioService {

    private final CuestionarioRepository cuestionarioRepository;

    public CuestionarioServiceImpl(CuestionarioRepository cuestionarioRepository) {
        this.cuestionarioRepository = cuestionarioRepository;
    }

    @Override
    public Cuestionario save(Cuestionario cuestionario) {
        return cuestionarioRepository.save(cuestionario);
    }

    @Override
    public Cuestionario update(Cuestionario cuestionario, Long cuestionarioId) {

        Optional<Cuestionario> cuestionarioEncontrado =
                cuestionarioRepository.findById(cuestionarioId);

        if(cuestionarioEncontrado.isPresent()){
            Cuestionario c = cuestionarioEncontrado.get();
            c.setPregunta1(cuestionario.getPregunta1());
            c.setPregunta2(cuestionario.getPregunta2());
            c.setPregunta3(cuestionario.getPregunta3());
            c.setComentario(cuestionario.getComentario());
            return cuestionarioRepository.save(c);
        }

        return null;
    }

    @Override
    public Optional<Cuestionario> findById(Long cuestionarioId) {
        return cuestionarioRepository.findById(cuestionarioId);
    }

    @Override
    public List<Cuestionario> findAll() {
        return cuestionarioRepository.findAll();
    }

    @Override
    public void deleteById(Long cuestionarioId) {
        cuestionarioRepository.deleteById(cuestionarioId);
    }
}