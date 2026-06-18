package com.ladrillera.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ladrillera.entity.Producto;
import com.ladrillera.repository.ProductoRepository;



@Service
public class ProductoServiceImpl implements ProductoService {

	
	@Autowired
    private ProductoRepository repoProducto;

    @Override
    public List<Producto> filtrar() {
        return repoProducto.findAll();
    }
}
