package edu.utvt.examen1.controllers;

import edu.utvt.examen1.data.entitis.Estudiante;
import edu.utvt.examen1.data.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    // 1️⃣ GET por id
    @GetMapping("/{id}")
    public Optional<Estudiante> getEstudianteById(@PathVariable Long id) {
        return estudianteService.findById(id);
    }

    // 2️⃣ PUT para actualizar
    @PutMapping("/update/{id}")
    public Estudiante updateEstudiante(@RequestBody Estudiante estudiante, @PathVariable Long id) {
        return estudianteService.update(estudiante, id);
    }

    // 3️⃣ DELETE
    @DeleteMapping("/delete/{id}")
    public void deleteEstudiante(@PathVariable Long id) {
        estudianteService.deleteById(id);
    }

    // 4️⃣ GET todos
    @GetMapping("/all")
    public List<Estudiante> getAllEstudiantes() {
        return estudianteService.findAll();
    }

    // 5️⃣ POST para crear
    @PostMapping("/create")
    public Estudiante createEstudiante(@RequestBody Estudiante estudiante) {
        return estudianteService.save(estudiante);
    }
}