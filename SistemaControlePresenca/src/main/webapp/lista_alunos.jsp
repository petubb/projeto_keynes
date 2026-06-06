<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Lista de Alunos</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="container mt-5">
	<jsp:include page="navbar.jsp" />
	<h2 class="mb-4">Alunos Cadastrados</h2>
	<table class="table table-hover">

		<a href="novoAluno">+ Novo Aluno</a>

		<thead class="table-dark">
			<tr>
				<th>ID</th>
				<th>Nome</th>
				<th>Matrícula</th>
				<th>Status</th>
				<th>Turma</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="aluno" items="${listaAlunos}">
				<tr>
					<td>${aluno.id}</td>
					<td>${aluno.nome}</td>
					<td>${aluno.matricula}</td>
					<td>${aluno.ativo ? 'Ativo' : 'Inativo'}</td>

					<td><c:choose>
							<c:when
								test="${not empty aluno.turma and not empty aluno.turma.nome}">
                        ${aluno.turma.nome}
                    </c:when>
							<c:otherwise>
                        Sem Turma
                    </c:otherwise>
						</c:choose></td>
				<td class="text-center">
                                    <a href="atualizarAluno?id=${aluno.id}" class="btn btn-warning btn-sm fw-bold me-1">Editar</a>
                                    <a href="excluirAluno?id=${aluno.id}" class="btn btn-danger btn-sm fw-bold" 
                                       onclick="return confirm('Tem certeza que deseja excluir esse aluno?')">Excluir</a>
                                </td>		
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>
