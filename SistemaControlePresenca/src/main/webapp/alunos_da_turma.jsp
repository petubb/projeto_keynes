<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Alunos da Turma</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">
    <jsp:include page="navbar.jsp" />
    
    <div class="d-flex justify-content-between align-items-center mb-4 mt-4">
        <h2>Alunos Integrantes da Turma de ${turma.nome}</h2>
        <a href="turmas" class="btn btn-secondary fw-bold">Voltar para Turmas</a>
    </div>
    
    <table class="table table-striped align-middle">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Nome do Aluno</th>
                <th>Matrícula</th>
                <th>Status</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${not empty listaAlunosFiltrados}">
                    <c:forEach var="aluno" items="${listaAlunosFiltrados}">
                        <tr>
                            <td>${aluno.id}</td>
                            <td>${aluno.nome}</td>
                            <td>${aluno.matricula}</td>
                            <td>
                                <span class="badge ${aluno.ativo ? 'bg-success' : 'bg-danger'}">
                                    ${aluno.ativo ? 'Ativo' : 'Inativo'}
                                </span>
                            </td>
                        </tr>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <tr>
                        <td colspan="4" class="text-center text-muted p-4">
                            Nenhum aluno cadastrado ainda
                        </td>
                    </tr>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</body>
</html>