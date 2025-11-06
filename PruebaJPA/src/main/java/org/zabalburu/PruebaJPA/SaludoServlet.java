package org.zabalburu.PruebaJPA;

import java.io.IOException;

import org.zabalburu.PruebaJPA.dao.CitaJPA;
import org.zabalburu.PruebaJPA.service.CitasService;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/hola")
public class SaludoServlet extends HttpServlet {
	
  @Inject
  private CitasService service;
   
  @Inject
  private CitaJPA dao;
  
  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {

      response.setContentType("text/html;charset=UTF-8");
      try (var out = response.getWriter()) {
    	  out.print(dao.consultaPrueba());
      }
  }
}
