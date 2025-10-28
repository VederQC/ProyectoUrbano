package com.tutransporte.backend.repository;


import com.tutransporte.backend.entity.Paradero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParaderoRepository extends JpaRepository<Paradero, Integer> {
}
