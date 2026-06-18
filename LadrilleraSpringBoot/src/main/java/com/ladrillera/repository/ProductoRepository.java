package com.ladrillera.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ladrillera.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer>{

}
