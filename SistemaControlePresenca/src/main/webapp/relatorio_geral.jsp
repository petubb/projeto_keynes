<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Relatório Geral de Frequência</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <jsp:include page="navbar.jsp" />

    <div class="container mt-5">
        <h2 class="mb-4">Relatório Geral de Presença</h2>
        
        <div class="card shadow-sm">
            <div class="card-body p-0">
                <table class="table table-hover table-striped mb-0">
                    <thead class="table-dark">
                        <tr>
                            <th>Matrícula</th>
                            <th>Nome do Aluno</th>
                            <th class="text-center">Aulas Assistidas</th>
                            <th>Percentual de Presença</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="rel" items="${listaGeral}">
                            <tr>
                                <td class="align-middle">${rel.matricula}</td>
                                <td class="align-middle fw-bold">${rel.nome}</td>
                                <td class="text-center align-middle">${rel.totalPresencas} de ${rel.totalAulas}</td>
                                <td class="align-middle" style="width: 30%;">
                                    <div class="progress" style="height: 25px;">
                                        <div class="progress-bar ${rel.percentual >= 75 ? 'bg-success' : 'bg-danger'} fw-bold" 
                                             role="progressbar" 
                                             style="width: ${rel.percentual}%;" 
                                             aria-valuenow="${rel.percentual}" aria-valuemin="0" aria-valuemax="100">
                                            ${rel.percentual}%
                                        </div>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>