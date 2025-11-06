package org.zabalburu.PruebaJPA.dao;

import java.util.List;

import org.zabalburu.PruebaJPA.modelo.Paciente;

public interface PacienteDAO {
	Paciente nuevoPaciente(Paciente nuevo);
	void eliminarPaciente(Integer id);
	Paciente modificarPaciente(Paciente modificar);
	Paciente getPaciente(Integer id);
	List<Paciente> getPacientes();
	Paciente getPaciente(String nombre, String apellidos);
	List<Paciente> buscarPaciente(String busqueda);
}
