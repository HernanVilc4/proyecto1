package com.example.proyecto1.controller;

import com.example.proyecto1.entity.Marca;
import com.example.proyecto1.service.MarcaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/marca")
public class MarcaController {

    @Autowired
    private MarcaService marcaService;

    @GetMapping()
    public ResponseEntity<List<Marca>> list() {
        return ResponseEntity.ok().body(marcaService.listar());
    }

    @PostMapping()
    public ResponseEntity<Marca> save(@RequestBody Marca marca) {
        return ResponseEntity.ok(marcaService.guardar(marca));
    }

    @PutMapping()
    public ResponseEntity<Marca> update(@RequestBody Marca marca) {
        return ResponseEntity.ok(marcaService.actualizar(marca));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Marca> listById(@PathVariable Integer id) {
        return ResponseEntity.ok().body(marcaService.listarPorId(id).get());
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Integer id) {
        marcaService.eliminarPorId(id);
        return "Eliminacion Correcta";
    }
}
