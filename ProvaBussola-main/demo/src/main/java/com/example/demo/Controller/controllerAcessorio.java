package com.example.demo.Controller;

import com.example.demo.Model.modelAcessorio;
import com.example.demo.Service.serviceAcessorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/acessorios")
public class controllerAcessorio {

    @Autowired
    private serviceAcessorio service;

    @GetMapping
    public List<modelAcessorio> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<modelAcessorio> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public modelAcessorio criar(@RequestBody modelAcessorio acessorio) {
        return service.criar(acessorio);
    }

    @PutMapping("/{id}")
    public modelAcessorio atualizar(@PathVariable Long id, @RequestBody modelAcessorio acessorioAtualizado) {
        return service.atualizar(id, acessorioAtualizado);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}