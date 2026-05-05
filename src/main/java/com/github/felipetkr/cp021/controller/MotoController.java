package com.github.felipetkr.cp021.controller;

import org.springframework.web.bind.annotation.*;
import com.github.felipetkr.cp021.model.Moto;
import com.github.felipetkr.cp021.repository.MotoRepository;
import java.util.List;

@RestController
@RequestMapping("/motos")
public class MotoController {

    private final MotoRepository repository;

    public MotoController(MotoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Moto> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Moto buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Moto cadastrar(@RequestBody Moto moto) {
        return repository.save(moto);
    }

    @PutMapping("/{id}")
    public Moto atualizar(@PathVariable Long id, @RequestBody Moto moto) {
        moto.setId(id);
        return repository.save(moto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}