package com.ladrillera.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ladrillera.entity.Linea;
import com.ladrillera.repository.LineaRepository;

@Service
public class LineaServiceImpl implements LineaService {

    @Autowired
    private LineaRepository repoLinea;

    @Override
    public List<Linea> filtrar() {
        return repoLinea.findAll();
    }
}
