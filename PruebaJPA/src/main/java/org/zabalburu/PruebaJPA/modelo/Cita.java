package org.zabalburu.PruebaJPA.modelo;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "citas")
@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Cita implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4408056533186635176L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private Date fechaCita;
	private String motivo;
	
	@ManyToOne
	@JoinColumn(name = "id_paciente")
	private Paciente paciente;

	/*@Override
	public String toString() {
		return "Cita [id=" + id + ", fechaCita=" + fechaCita + ", motivo=" + motivo + "]";
	}*/

	
	
}
