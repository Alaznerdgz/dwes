package org.zabalburu.PruebaJPA.controller;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.zabalburu.PruebaJPA.cdi.MensajeCDI;
import org.zabalburu.PruebaJPA.modelo.Cita;
import org.zabalburu.PruebaJPA.modelo.Paciente;
import org.zabalburu.PruebaJPA.service.CitasService;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class CitasController
 */
@WebServlet("/citas")
public class CitasController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private final static DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");

	@Inject
	private CitasService service;
	
	@Inject
	private MensajeCDI mensajeCDI;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public CitasController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String pagina = null;
		String accion = request.getParameter("accion");
		if (accion == null) {
			request.setAttribute("citas", service.getCitasPendientes());
			request.setAttribute("pacientes", service.getPacientes());
			pagina = "index.jsp";
		} else {
			switch (accion.toLowerCase()) {
				case "solicitarcita": 
					pagina = solicitarCita(request,response);
					break;
				case "crearcita": 
					pagina = crearCita(request,response);
					break;
				case "eliminar":
					pagina = eliminarCita(request,response);
					break;
			}
		}
		request.getRequestDispatcher(pagina).forward(request, response);
	}

	private String eliminarCita(HttpServletRequest request, HttpServletResponse response) {
		Integer p = Integer.parseInt(request.getParameter("p"));
		Integer id = Integer.parseInt(request.getParameter("id"));
		
		HttpSession sesion = request.getSession();
		Paciente paciente = (Paciente) sesion.getAttribute("paciente");
		
		
		// Usando el id para eliminar
		service.eliminarCita(id);
		// Hay que eliminar la cita del paciente
		Cita eliminar = new Cita();
		eliminar.setId(id);
		if (paciente != null) {
			paciente.getCitas().remove(eliminar);
		}
		
		// Usando la cita completa
		/*Cita eliminar = new Cita();
		eliminar.setId(id);
		eliminar.setPaciente(paciente);
		service.eliminarCita(eliminar);*/
		
		mensajeCDI.setRole("alert alert-info");
		mensajeCDI.setMessage("Cita eliminada con ÉXITO!");
		
		if (p == 1) {
			request.setAttribute("citas", service.getCitasPendientes());
			request.setAttribute("pacientes", service.getPacientes());
			return "index.jsp";
		} 
		Date ahora = new Date();
		request.setAttribute("ahora", df.format(ahora));
		sesion.setAttribute("paciente", paciente);
		return "paciente.jsp";
	}

	private String crearCita(HttpServletRequest request, HttpServletResponse response) {
		Cita c = new Cita();
		HttpSession sesion = request.getSession();
		Paciente p = (Paciente) sesion.getAttribute("paciente");
		c.setPaciente(p);
		Date fechaCita = new Date();
		try {
			fechaCita = df.parse(request.getParameter("fecha"));
		} catch (ParseException e) {

		}
		c.setFechaCita(fechaCita);
		c.setMotivo(request.getParameter("motivo"));
		service.nuevaCita(c);
		Date ahora = new Date();
		request.setAttribute("ahora", df.format(ahora));
		sesion.setAttribute("paciente", p);
		mensajeCDI.setRole("alert alert-info");
		mensajeCDI.setMessage("Cita creada con ÉXITO!");
		return "paciente.jsp";
	}

	private String solicitarCita(HttpServletRequest request, HttpServletResponse response) {
		Integer id = Integer.parseInt(request.getParameter("paciente"));
		Paciente p = service.getPaciente(id);
		HttpSession sesion = request.getSession();
		sesion.setAttribute("paciente", p);
		Date ahora = new Date();
		request.setAttribute("ahora", df.format(ahora));
		return "paciente.jsp";
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
