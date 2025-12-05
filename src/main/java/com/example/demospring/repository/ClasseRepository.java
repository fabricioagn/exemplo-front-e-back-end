package com.example.demospring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demospring.model.Classe;

@Repository
public interface ClasseRepository extends JpaRepository<Classe, Long> {    
}
