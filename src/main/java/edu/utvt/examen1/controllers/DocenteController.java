package edu.utvt.examen1.controllers;

import edu.utvt.examen1.data.entitis.Docente;
import edu.utvt.examen1.data.services.DocenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/docentes")
public class DocenteController {

    @Autowired
    private DocenteService docenteService;

    // 1️⃣ GET por id
    @GetMapping("/{id}")
    public ResponseEntity<Docente> getDocenteById(@PathVariable Long id) {
        return ResponseEntity.of(docenteService.findById(id));
    }

    // 2️⃣ PUT para actualizar
    @PutMapping("/update/{id}")
    public ResponseEntity<Docente> updateDocente(@RequestBody Docente docente, @PathVariable Long id) {
        Docente updated = docenteService.update(docente, id);
        return ResponseEntity.ok(updated);
    }

    // 3️⃣ DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteDocente(@PathVariable Long id) {
        docenteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 4️⃣ GET todos
    @GetMapping("/all")
    public List<Docente> getAllDocentes() {
        return docenteService.findAll();
    }

    // 5️⃣ POST para crear
    @PostMapping("/create")
    public ResponseEntity<Docente> createDocente(@RequestBody Docente docente) {
        Docente created = docenteService.save(docente);
        return ResponseEntity.ok(created);
    }
}