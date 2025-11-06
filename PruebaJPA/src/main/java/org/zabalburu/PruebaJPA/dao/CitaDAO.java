package org.zabalburu.PruebaJPA.dao;

import java.util.List;

import org.zabalburu.PruebaJPA.modelo.Cita;

public interface CitaDAO {

	Cita nuevaCita(Cita nueva);
	Cita modificarCita(Cita modificada);
	void eliminarCita(Integer id);
	void eliminarCita(Cita eliminar);
	Cita getCita(Integer id);
	List<Cita> getCitasPendientes();
	
}
