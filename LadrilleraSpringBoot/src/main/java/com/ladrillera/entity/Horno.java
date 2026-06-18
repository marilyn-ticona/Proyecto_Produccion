package com.ladrillera.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_horno")
public class Horno {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idHorno")
    private int idHorno;
	
	 @Column(name = "nombre", nullable = false, unique = true, length = 100)
	    private String nombre;

	    @Column(name = "estado", nullable = false, length = 20)
	    private String estado;

		public Horno() {
			super();
		}

		public int getIdHorno() {
			return idHorno;
		}

		public void setIdHorno(int idHorno) {
			this.idHorno = idHorno;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getEstado() {
			return estado;
		}

		public void setEstado(String estado) {
			this.estado = estado;
		}
	    
	    
}
