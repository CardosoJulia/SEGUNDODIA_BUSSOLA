package com.example.demo.Service;

import com.example.demo.Model.modelVeiculo;
import com.example.demo.Repository.interfaceVeiculo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class serviceVeiculo {

    @Autowired
    private interfaceVeiculo repository;

    public List<modelVeiculo> listarTodos() {
        return repository.findAll();
    }

    public Optional<modelVeiculo> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public modelVeiculo criar(modelVeiculo veiculo) {
        return repository.save(veiculo);
    }

    public modelVeiculo atualizar(Long id, modelVeiculo veiculoAtualizado) {
        return repository.findById(id).map(veiculo -> {
            veiculo.setModelo(veiculoAtualizado.getModelo());
            veiculo.setAnoFabricacao(veiculoAtualizado.getAnoFabricacao());
            veiculo.setPlaca(veiculoAtualizado.getPlaca());
            veiculo.setAcessorios(veiculoAtualizado.getAcessorios());
            return repository.save(veiculo);
        }).orElseThrow(() -> new RuntimeException("Veículo não encontrado"));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}