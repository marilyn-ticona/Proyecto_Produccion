package com.ladrillera.entity;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_quema")
public class Quema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idQuema")
    private int idQuema;

    @ManyToOne
    @JoinColumn(name = "idHorno")
    private Horno horno;

    @ManyToOne
    @JoinColumn(name = "idObrero")
    private Obrero obrero;

    private LocalDate fecha;
    private String estado;

    public Quema() {
        super();
    }

	public int getIdQuema() {
		return idQuema;
	}

	public void setIdQuema(int idQuema) {
		this.idQuema = idQuema;
	}

	public Horno getHorno() {
		return horno;
	}

	public void setHorno(Horno horno) {
		this.horno = horno;
	}

	public Obrero getObrero() {
		return obrero;
	}

	public void setObrero(Obrero obrero) {
		this.obrero = obrero;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
    
}