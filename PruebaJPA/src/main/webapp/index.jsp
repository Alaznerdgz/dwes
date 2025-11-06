<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<!doctype html>
<html lang="en">
<head>
<!-- Required meta tags -->
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">

<!-- Bootstrap CSS -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">

<title>Gestión de Citas</title>
</head>
<body>
	<div class="container mt-5">
		<div class="row text-center">
			<h2>Gestión de Citas</h2>
		</div>
		<c:if test="${! empty mensajeCDI }">
		<div class="row">
			<div class="col-3"></div>
			<div class="col-6">
				<div class="${mensajeCDI.role }">${mensajeCDI.message }</div>
			</div>
		</div>
		</c:if>
		<div class="row">
			<div class="col-3"></div>
			<div class="col-6">
				<h4>Nueva Cita</h4>
			</div>
		</div>
		<div class="row">
			<div class="col-3"></div>
			<div class="col-6">
				<form action="citas">
				  <div class="mb-3">
				    <label for="paciente" class="form-label">Paciente</label>
				    <select class="form-select" aria-label="Seleccionar paciente" name="paciente">
					  <c:forEach var="p" items="${pacientes }">
					  	<option value="${p.id }">${p.apellidos }, ${p.nombre }</option>
					  </c:forEach>
					</select>
				  </div>
				   <button type="submit" class="btn btn-primary" name="accion" value="solicitarCita">Enviar</button>
				</form>
			</div>
		</div>
		<div class="row">
			<div class="col-3"></div>
			<div class="col-6">
				<h4>Citas Pendientes</h4>
			</div>
		</div>
		<c:if test="${empty citas }">
			<div class="row">
				<div class="col-3"></div>
				<div class="col-6">
					<div class="alert alert-info">No hay citas pendientes</div>
				</div>
			</div>
		</c:if>
		<c:if test="${!empty citas }">
			<div class="row">
				<div class="col-3"></div>
				<div class="col-6">
					<table class="table table-striped">
						<thead>
							<tr>
								<th scope="col">#</th>
								<th scope="col">Fecha</th>
								<th scope="col">Hora</th>
								<th scope="col">Paciente</th>
								<th></th>								
							</tr>
						</thead>
						<tbody>
							<c:forEach var="c" items="${citas }">
								<tr>
									<th scope="row">${c.id }</th>
									<td><fmt:formatDate value="${c.fechaCita }" type="date" pattern="dd MMM yy"/> </td>
									<!-- <td><fmt:formatDate value="${c.fechaCita }" type="time" timeStyle="short"/> </td>-->
									<td><fmt:formatDate value="${c.fechaCita }" pattern="HH:mm"/></td>
									<td>${ c.paciente.nombre } ${ c.paciente.apellidos }</td>
									<td><a href="citas?accion=eliminar&id=${c.id }&p=1"><svg class="text-danger" xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-trash" viewBox="0 0 16 16">
  <path d="M5.5 5.5A.5.5 0 0 1 6 6v6a.5.5 0 0 1-1 0V6a.5.5 0 0 1 .5-.5m2.5 0a.5.5 0 0 1 .5.5v6a.5.5 0 0 1-1 0V6a.5.5 0 0 1 .5-.5m3 .5a.5.5 0 0 0-1 0v6a.5.5 0 0 0 1 0z"/>
  <path d="M14.5 3a1 1 0 0 1-1 1H13v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V4h-.5a1 1 0 0 1-1-1V2a1 1 0 0 1 1-1H6a1 1 0 0 1 1-1h2a1 1 0 0 1 1 1h3.5a1 1 0 0 1 1 1zM4.118 4 4 4.059V13a1 1 0 0 0 1 1h6a1 1 0 0 0 1-1V4.059L11.882 4zM2.5 3h11V2h-11z"/>
</svg></a></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</div>
		</c:if>
	</div>

	<!-- Optional JavaScript; choose one of the two! -->

	<!-- Option 1: Bootstrap Bundle with Popper -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"
		integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM"
		crossorigin="anonymous"></script>

	<!-- Option 2: Separate Popper and Bootstrap JS -->
	<!--
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.9.2/dist/umd/popper.min.js" integrity="sha384-IQsoLXl5PILFhosVNubq5LC7Qb9DXgDA9i+tQ8Zj3iwWAwPtgFTxbJ8NT4GN1R8p" crossorigin="anonymous"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.min.js" integrity="sha384-cVKIPhGWiC2Al4u+LWgxfKTRIcfu0JTxR+EQDz/bgldoEyl4H0zUF0QKbrJ0EcQF" crossorigin="anonymous"></script>
    -->
</body>
</html>