package com.kursusmasak.repository;

import com.kursusmasak.model.Instruktur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstrukturRepository extends JpaRepository<Instruktur, Long> {
}