package com.ladrillera.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ladrillera.entity.Obrero;
import com.ladrillera.repository.ObreroRepository;


@Service
public class ObreroServiceImpl implements ObreroService {

	 @Autowired
	    private ObreroRepository repoObrero;

	    @Override
	    public List<Obrero> filtrar() {
	        return repoObrero.findAll();
	    }
}
