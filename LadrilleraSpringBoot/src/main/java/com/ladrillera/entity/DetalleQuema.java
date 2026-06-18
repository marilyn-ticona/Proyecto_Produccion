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
@Table(name = "tb_detallequema")
public class DetalleQuema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDetalleQuema")
    private int idDetalleQuema;

    @ManyToOne
    @JoinColumn(name = "idQuema")
    private Quema quema;

    @ManyToOne
    @JoinColumn(name = "idProducto")
    private Producto producto;

    @Column(name = "cantidad")
    private int cantidad;

    @Column(name = "estado", length = 20)
    private String estado;

    public DetalleQuema() {
        super();
    }

	public int getIdDetalleQuema() {
		return idDetalleQuema;
	}

	public void setIdDetalleQuema(int idDetalleQuema) {
		this.idDetalleQuema = idDetalleQuema;
	}

	public Quema getQuema() {
		return quema;
	}

	public void setQuema(Quema quema) {
		this.quema = quema;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
    
    
}
