package com.ladrillera.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.ladrillera.entity.Stock;

import com.ladrillera.repository.StockRepository;

@Service
public class StockServiceImpl implements StockService{

	
	@Autowired
    private StockRepository repoStock;

    @Override
    public List<Stock> listar() {
        return repoStock.findAll();
    }
}
