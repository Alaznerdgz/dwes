package org.zabalburu.PruebaJPA.service;

import java.util.List;

import org.zabalburu.PruebaJPA.dao.CitaDAO;
import org.zabalburu.PruebaJPA.dao.PacienteDAO;
import org.zabalburu.PruebaJPA.modelo.Cita;
import org.zabalburu.PruebaJPA.modelo.Paciente;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CitasService {

	@Inject
	private PacienteDAO pacienteDAO;
	
	@Inject
	private CitaDAO citaDAO;
	
	public Cita nuevaCita(Cita nueva) {
		return citaDAO.nuevaCita(nueva);
	}
	
	public Cita modificarCita(Cita modificada) {
		return citaDAO.modificarCita(modificada);
	}
	
	public void eliminarCita(Integer id) {
		citaDAO.eliminarCita(id);
	}
	
	public void eliminarCita(Cita c) {
		citaDAO.eliminarCita(c);
	}
	
	public Cita getCita(Integer id) {
		return citaDAO.getCita(id);
	}

	public Paciente nuevoPaciente(Paciente nuevo) {
		return pacienteDAO.nuevoPaciente(nuevo);
	}
	
	public void eliminarPaciente(Integer id) {
		pacienteDAO.eliminarPaciente(id);
	}
	
	public Paciente modificarPaciente(Paciente modificar) {
		return pacienteDAO.modificarPaciente(modificar);
	}
	
	public Paciente getPaciente(Integer id) {
		return pacienteDAO.getPaciente(id);
	}
	
	public List<Paciente> getPacientes() {
		return pacienteDAO.getPacientes();
	}
	
	public List<Cita> getCitasPendientes() {
		return citaDAO.getCitasPendientes();
	}
}
