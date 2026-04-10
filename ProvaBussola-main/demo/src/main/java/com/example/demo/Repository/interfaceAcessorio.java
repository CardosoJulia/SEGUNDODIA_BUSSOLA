package com.example.demo.Repository;

import com.example.demo.Model.modelAcessorio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface interfaceAcessorio extends JpaRepository<modelAcessorio, Long> {
}