package com.ladrillera.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_producto")
public class Producto {

	   @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "idProducto")
	    private int idProducto;
	   
	   
	   @ManyToOne
	    @JoinColumn(name = "idCategoria", nullable = false)
	    private Categoria categoriaProducto;
	   
	    @Column(name = "nombre", nullable = false, length = 100)
	    private String nombre;
	    
	    @Column(name = "estado", nullable = false, length = 20)
	    private String estado;

		public Producto() {
			super();
		}

		public int getIdProducto() {
			return idProducto;
		}

		public void setIdProducto(int idProducto) {
			this.idProducto = idProducto;
		}

		public Categoria getCategoriaProducto() {
			return categoriaProducto;
		}

		public void setCategoriaProducto(Categoria categoriaProducto) {
			this.categoriaProducto = categoriaProducto;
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
