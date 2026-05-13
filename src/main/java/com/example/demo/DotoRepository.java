package com.example.demo;

import com.example.demo.models.Doto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

// CRUD-Create Read Update Delete
public interface DotoRepository extends JpaRepository<Doto,Long>{

}
