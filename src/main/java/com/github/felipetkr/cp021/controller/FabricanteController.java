package com.github.felipetkr.cp021.controller;

import org.springframework.web.bind.annotation.*;
import com.github.felipetkr.cp021.model.Fabricante;
import com.github.felipetkr.cp021.repository.FabricanteRepository;
import java.util.List;

@RestController
@RequestMapping("/fabricantes")
public class FabricanteController {

    private final FabricanteRepository repository;

    public FabricanteController(FabricanteRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Fabricante> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Fabricante buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Fabricante cadastrar(@RequestBody Fabricante fabricante) {
        return repository.save(fabricante);
    }

    @PutMapping("/{id}")
    public Fabricante atualizar(@PathVariable Long id, @RequestBody Fabricante fabricante) {
        fabricante.setId(id);
        return repository.save(fabricante);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
