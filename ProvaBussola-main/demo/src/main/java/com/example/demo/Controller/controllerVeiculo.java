package com.example.demo.Controller;

import com.example.demo.Model.modelVeiculo;
import com.example.demo.Service.serviceVeiculo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/veiculos")
public class controllerVeiculo {

    @Autowired
    private serviceVeiculo service;

    @GetMapping
    public List<modelVeiculo> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<modelVeiculo> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public modelVeiculo criar(@RequestBody modelVeiculo veiculo) {
        return service.criar(veiculo);
    }

    @PutMapping("/{id}")
    public modelVeiculo atualizar(@PathVariable Long id, @RequestBody modelVeiculo veiculoAtualizado) {
        return service.atualizar(id, veiculoAtualizado);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}