package com.example.demo.Repository;

import com.example.demo.Model.modelVeiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface interfaceVeiculo extends JpaRepository<modelVeiculo, Long> {
}