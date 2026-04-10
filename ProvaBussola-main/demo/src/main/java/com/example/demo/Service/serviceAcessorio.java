package com.example.demo.Service;

import com.example.demo.Model.modelAcessorio;
import com.example.demo.Repository.interfaceAcessorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class serviceAcessorio {

    @Autowired
    private interfaceAcessorio repository;

    public List<modelAcessorio> listarTodos() {
        return repository.findAll();
    }

    public Optional<modelAcessorio> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public modelAcessorio criar(modelAcessorio acessorio) {
        return repository.save(acessorio);
    }

    public modelAcessorio atualizar(Long id, modelAcessorio acessorioAtualizado) {
        return repository.findById(id).map(acessorio -> {
            acessorio.setNome(acessorioAtualizado.getNome());
            return repository.save(acessorio);
        }).orElseThrow(() -> new RuntimeException("Acessório não encontrado"));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}