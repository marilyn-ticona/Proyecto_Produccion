package com.ladrillera.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ladrillera.entity.ControlProduccion;
import com.ladrillera.repository.ControlProduccionRepository;

@Service

public class ControlProduccionServiceImpl implements ControlProduccionService{

	
	@Autowired
    private ControlProduccionRepository repoCP;

    @Override
    public List<ControlProduccion> listar() {
        
        return repoCP.findAll();
    }

    @Override
    public void registrar(ControlProduccion obj) {
    	try {
        repoCP.save(obj);
    	} catch (Exception e) {

		}}
    	
    	@Override
    	public void actualizar(ControlProduccion obj) {
    	    try {
    	        repoCP.save(obj); 
    	    } catch (Exception e) {
    	       
    	    }
    	}
    	
    	@Override
        public ControlProduccion buscarPorId(int id) {
            return repoCP.findById(id).orElse(null);
        }
    	
    	

        
        @Override
        public void eliminar(int id) {
            repoCP.deleteById(id);
        }
}
