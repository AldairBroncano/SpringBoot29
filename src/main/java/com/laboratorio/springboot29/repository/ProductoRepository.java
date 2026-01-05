package com.laboratorio.springboot29.repository;

import com.laboratorio.springboot29.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {



}
