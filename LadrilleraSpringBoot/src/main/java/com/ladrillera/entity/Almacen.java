package com.ladrillera.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_almacen")
public class Almacen {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "idAlmacen")
	    private int idAlmacen;
	
	  @ManyToOne
	    @JoinColumn(name = "idProducto", nullable = false)
	    @JsonIgnoreProperties({"listaProducto"})
	    private Producto alamacenProducto;
	  
	  @Column(name = "nombre", nullable = false, length = 100)
	    private String nombre;
	    
	  
	  @Column(name = "tipo", nullable = false, length = 50)
	    private String tipo;
	    
	   
	    @Column(name = "estado", nullable = false, length = 20)
	    private String estado;


		public Almacen() {
			super();
		}


		public int getIdAlmacen() {
			return idAlmacen;
		}


		public void setIdAlmacen(int idAlmacen) {
			this.idAlmacen = idAlmacen;
		}


		public Producto getAlamacenProducto() {
			return alamacenProducto;
		}


		public void setAlamacenProducto(Producto alamacenProducto) {
			this.alamacenProducto = alamacenProducto;
		}


		public String getNombre() {
			return nombre;
		}


		public void setNombre(String nombre) {
			this.nombre = nombre;
		}


		public String getTipo() {
			return tipo;
		}


		public void setTipo(String tipo) {
			this.tipo = tipo;
		}


		public String getEstado() {
			return estado;
		}


		public void setEstado(String estado) {
			this.estado = estado;
		}
	    
	    
}
