package org.zabalburu.PruebaJPA.dao;

import java.util.List;

import org.zabalburu.PruebaJPA.modelo.Paciente;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PacienteJPA implements PacienteDAO {

	@PersistenceContext
	private EntityManager em;
	
	@Override
	public Paciente nuevoPaciente(Paciente nuevo) {
		em.persist(nuevo);
		return nuevo;
	}

	@Override
	public void eliminarPaciente(Integer id) {
		/*Paciente p = getPaciente(id);
		if (p != null) {
			em.remove(p);
		}*/
		Paciente eliminar = new Paciente();
		eliminar.setId(id);
		em.remove(eliminar);
	}

	@Override
	public Paciente modificarPaciente(Paciente modificar) {
		return em.merge(modificar);
	}

	/**
	 * Recupera un paciente con todas sus citas
	 * 
	 * @param id : El identificador del paciente
	 * 
	 * @return El paciente si existe. Si no existe retorna {@code null}
	 * 
	 */
	@Override
	public Paciente getPaciente(Integer id) {
		Paciente p = em.find(Paciente.class, id);
		//p.getCitas().size();
		//Hibernate.initialize(p.getCitas());
		Query q = em.createQuery(
		"""
			Select p
			From Paciente p JOIN FETCH p.citas
			Where p.id = :idPaciente	
		""");
		//	q.setParameter(1, id); // Where p.id = ?1
		q.setParameter("idPaciente", id);
		try {
			p = (Paciente) q.getSingleResult();
		} catch (NoResultException ex) {
			p = null;
		}
		return p;
	}

	@Override
	public List<Paciente> getPacientes() {
		Query q = em.createQuery(
		"""
		   Select p
		   From Paciente p
		   Order By p.apellidos, p.nombre
		"""
		);
		return q.getResultList();
	}

	@Override
	public Paciente getPaciente(String nombre, String apellidos) {
		/*Query q = em.createQuery(
			"""
				Select p
				From Paciente p
				Where p.nombre = :nombre and p.apellidos = :apellidos
			"""
		);*/
		TypedQuery<Paciente> q = em.createQuery(
			"""
				Select p
				From Paciente p
				Where p.nombre = :nombre and p.apellidos = :apellidos
			""",
			Paciente.class
		);
		q.setParameter("nombre", nombre);
		q.setParameter("apellidos", apellidos);
		Paciente p = null;
		try {
			//p = (Paciente) q.getSingleResult();
			p = q.getSingleResult();
		} catch (NoResultException ex) {}
		return p;
	}

	@Override
	public List<Paciente> buscarPaciente(String busqueda) {
		Query q = em.createQuery(
			"""
				Select p
				From Paciente p
				Where lower(p.nombre) Like :busqueda or lower(p.apellidos) like :busqueda
			"""
		);
		q.setParameter("busqueda", "%%%s%%".formatted(busqueda.toLowerCase())); // %busqueda%
		return q.getResultList();
	}
	
	

}
