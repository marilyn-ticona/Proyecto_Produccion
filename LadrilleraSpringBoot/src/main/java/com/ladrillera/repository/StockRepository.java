package com.ladrillera.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ladrillera.entity.Stock;

public interface StockRepository extends JpaRepository<Stock, Integer>{

}
