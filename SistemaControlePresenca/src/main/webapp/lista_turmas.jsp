<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gerenciar Turmas</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
	<jsp:include page="navbar.jsp" />
    <div class="container mt-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="fw-bold text-secondary">Gerenciar Turmas</h2>
            <a href="cadastro_turmas.jsp" class="btn btn-primary fw-bold">+ Nova Turma</a>
        </div>

        <div class="card shadow-sm">
            <div class="card-body p-0">
                <table class="table table-striped table-hover align-middle mb-0">
                    <thead class="table-dark">
                        <tr>
                            <th width="10%">ID</th>
                            <th width="50%">Nome da Turma</th>
                            <th width="20%">Código</th>
                            <th width="20%" class="text-center">Ações</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="turma" items="${listaTurmas}">
                            <tr>
                                <td class="fw-bold">${turma.id}</td>
                                <td>${turma.nome}</td>
                                <td><span class="badge bg-secondary">${turma.codigo}</span></td>
                                <td class="text-center">
                                <a href="alunosDaTurma?id=${turma.id}" class="btn btn-info btn-sm fw-bold text-white me-1">Ver Alunos</a>
                                    <a href="editarTurma?id=${turma.id}" class="btn btn-warning btn-sm fw-bold me-1">Editar</a>
                                    <a href="excluirTurma?id=${turma.id}" class="btn btn-danger btn-sm fw-bold" 
                                       onclick="return confirm('Tem certeza que deseja excluir esta turma?')">Excluir</a>
                                </td>
                            </tr>
                        </c:forEach>
                        
                        <c:if var="vazio" test="${empty listaTurmas}">
                            <tr>
                                <td colspan="4" class="text-center text-muted py-4">Nenhuma turma cadastrada no sistema.</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
        
        <div class="mt-4">
            <a href="listarAlunos" class="btn btn-outline-secondary">Voltar para Alunos</a>
        </div>
    </div>
</body>
</html>