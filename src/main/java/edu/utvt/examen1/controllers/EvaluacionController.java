package edu.utvt.examen1.controllers;

import edu.utvt.examen1.data.entitis.Evaluacion;
import edu.utvt.examen1.data.service.EvaluacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/evaluaciones")
public class EvaluacionController {

    @Autowired
    private EvaluacionService evaluacionService;

    // 1️⃣ GET por id
    @GetMapping("/{id}")
    public ResponseEntity<Evaluacion> getEvaluacionById(@PathVariable Long id) {
        return ResponseEntity.of(evaluacionService.findById(id));
    }

    // 2️⃣ PUT para actualizar
    @PutMapping("/update/{id}")
    public ResponseEntity<Evaluacion> updateEvaluacion(@RequestBody Evaluacion evaluacion, @PathVariable Long id) {
        Evaluacion updated = evaluacionService.update(evaluacion, id);
        return ResponseEntity.ok(updated);
    }

    // 3️⃣ DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteEvaluacion(@PathVariable Long id) {
        evaluacionService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 4️⃣ GET todos
    @GetMapping("/all")
    public List<Evaluacion> getAllEvaluaciones() {
        return evaluacionService.findAll();
    }

    // 5️⃣ POST para crear
    @PostMapping("/create")
    public ResponseEntity<Evaluacion> createEvaluacion(@RequestBody Evaluacion evaluacion) {
        Evaluacion created = evaluacionService.save(evaluacion);
        return ResponseEntity.ok(created);
    }
}