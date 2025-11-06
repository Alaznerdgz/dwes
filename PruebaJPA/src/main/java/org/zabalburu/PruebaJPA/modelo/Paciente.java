package org.zabalburu.PruebaJPA.modelo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "pacientes")
@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Paciente implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 2975046806528229563L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@EqualsAndHashCode.Include
	private Integer id;
	
	private Date fechaAlta;
	
	@Column(
	  name = "nombre_paciente",
	  columnDefinition = "varchar(100)"
	)
	private String nombre;
	
	private String apellidos;
	
	@OneToMany(mappedBy = "paciente")
	@OrderBy("fechaCita desc")
	private List<Cita> citas;

	@Override
	public String toString() {
		return "Paciente [id=" + id + ", fechaAlta=" + fechaAlta + ", nombre=" + nombre + ", apellidos=" + apellidos
				+ "]";
	}
	
	
	
}
