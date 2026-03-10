package edu.utvt.examen1.controllers;

import edu.utvt.examen1.data.entitis.Cuestionario;
import edu.utvt.examen1.data.service.CuestionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/cuestionarios")
public class CuestionarioController {

    @Autowired
    private CuestionarioService cuestionarioService;

    // 1️⃣ GET por id
    @GetMapping("/{id}")
    public ResponseEntity<Cuestionario> getCuestionarioById(@PathVariable Long id) {
        return ResponseEntity.of(cuestionarioService.findById(id));
    }

    // 2️⃣ PUT para actualizar
    @PutMapping("/update/{id}")
    public ResponseEntity<Cuestionario> updateCuestionario(@RequestBody Cuestionario cuestionario, @PathVariable Long id) {
        Cuestionario updated = cuestionarioService.update(cuestionario, id);
        return ResponseEntity.ok(updated);
    }

    // 3️⃣ DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCuestionario(@PathVariable Long id) {
        cuestionarioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 4️⃣ GET todos
    @GetMapping("/all")
    public List<Cuestionario> getAllCuestionarios() {
        return cuestionarioService.findAll();
    }

    // 5️⃣ POST para crear
    @PostMapping("/create")
    public ResponseEntity<Cuestionario> createCuestionario(@RequestBody Cuestionario cuestionario) {
        Cuestionario created = cuestionarioService.save(cuestionario);
        return ResponseEntity.ok(created);
    }
}