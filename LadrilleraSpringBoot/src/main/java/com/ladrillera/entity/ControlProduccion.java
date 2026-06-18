package com.ladrillera.entity;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_controlproduccion")
public class ControlProduccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idControlProd") 
    private Integer idControlProd;

    @ManyToOne
    @JoinColumn(name = "idObrero") 
    private Obrero obrero;

    @ManyToOne
    @JoinColumn(name = "idLinea") 
    private Linea linea;

    @ManyToOne
    @JoinColumn(name = "idProducto") 
    private Producto producto;

    @Column(name = "turno")
    private String turno;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "cantidadProducida")
    private Integer cantidadProducida;

    @Column(name = "cantidadPerdida")
    private Integer cantidadPerdida;

    @Column(name = "estado")
    private String estado;

	public ControlProduccion() {
		super();
	}

	public Integer getIdControlProd() {
		return idControlProd;
	}

	public void setIdControlProd(Integer idControlProd) {
		this.idControlProd = idControlProd;
	}

	public Obrero getObrero() {
		return obrero;
	}

	public void setObrero(Obrero obrero) {
		this.obrero = obrero;
	}

	public Linea getLinea() {
		return linea;
	}

	public void setLinea(Linea linea) {
		this.linea = linea;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public String getTurno() {
		return turno;
	}

	public void setTurno(String turno) {
		this.turno = turno;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public Integer getCantidadProducida() {
		return cantidadProducida;
	}

	public void setCantidadProducida(Integer cantidadProducida) {
		this.cantidadProducida = cantidadProducida;
	}

	public Integer getCantidadPerdida() {
		return cantidadPerdida;
	}

	public void setCantidadPerdida(Integer cantidadPerdida) {
		this.cantidadPerdida = cantidadPerdida;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
    
    
    
}
