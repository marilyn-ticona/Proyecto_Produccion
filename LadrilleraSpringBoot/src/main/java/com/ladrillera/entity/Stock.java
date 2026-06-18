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
@Table(name = "tb_stock")
public class Stock {

	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "idStock")
	    private int idStock;
	 
	 @ManyToOne
	    @JoinColumn(name = "idAlmacen")
	    private Almacen idAlmacen;
	 
	 @ManyToOne
	    @JoinColumn(name = "idProducto")
	    private Producto idProducto;

	 
	   @Column(name = "cantidad", nullable = false, length = 100)
	    private String cantidad;


	   public Stock() {
		super();
	   }


	   public int getIdStock() {
		   return idStock;
	   }


	   public void setIdStock(int idStock) {
		   this.idStock = idStock;
	   }


	   public Almacen getIdAlmacen() {
		   return idAlmacen;
	   }


	   public void setIdAlmacen(Almacen idAlmacen) {
		   this.idAlmacen = idAlmacen;
	   }


	   public Producto getIdProducto() {
		   return idProducto;
	   }


	   public void setIdProducto(Producto idProducto) {
		   this.idProducto = idProducto;
	   }


	   public String getCantidad() {
		   return cantidad;
	   }


	   public void setCantidad(String cantidad) {
		   this.cantidad = cantidad;
	   }
	   
	   
}
