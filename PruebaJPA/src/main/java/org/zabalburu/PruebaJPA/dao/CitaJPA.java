package org.zabalburu.PruebaJPA.dao;

import java.util.Date;
import java.util.List;

import org.zabalburu.PruebaJPA.modelo.Cita;
import org.zabalburu.PruebaJPA.modelo.Paciente;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CitaJPA implements CitaDAO{
	
	// RESOURCE_LOCAL
	// EntityManager em = Persistence.createEntityManagerFactory("PU").createEntityManager();
	
	@PersistenceContext(unitName = "PU")
	private EntityManager em;
	
	@Override
	public Cita nuevaCita(Cita nueva) {
		em.persist(nueva);
		nueva.getPaciente().getCitas().add(nueva);
		return nueva;
	}

	@Override
	public Cita modificarCita(Cita modificada) {
		return em.merge(modificada);
	}

	@Override
	public void eliminarCita(Integer id) {
		em.remove(getCita(id));
		
	}
	
	public void eliminarCita(Cita eliminar) {
		em.remove(getCita(eliminar.getId()));
		eliminar.getPaciente().getCitas().remove(eliminar);
	}

	@Override
	public Cita getCita(Integer id) {
		return em.find(Cita.class, id);
	}
	
	
	public List<Paciente> consultaPrueba(){
		Query q = em.createQuery(
		   """
		   Select p 
		   From Paciente p JOIN FETCH p.citas
		   """
		);
		return q.getResultList();
	}

	@Override
	public List<Cita> getCitasPendientes() {
		Query q = em.createQuery(
			"""
			Select c 
			From Cita c
			Where c.fechaCita >= :hoy
			Order By c.fechaCita desc
			"""
		);
		q.setParameter("hoy", new Date());
		return q.getResultList();
	}
	

}
