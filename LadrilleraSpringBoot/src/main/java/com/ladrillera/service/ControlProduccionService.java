package com.ladrillera.service;
import java.util.List;

import com.ladrillera.entity.ControlProduccion;


public interface ControlProduccionService {

	List<ControlProduccion> listar();

	void registrar(ControlProduccion obj);

	void actualizar(ControlProduccion obj);
	
	ControlProduccion buscarPorId(int id);

	void eliminar(int id);


	
}
