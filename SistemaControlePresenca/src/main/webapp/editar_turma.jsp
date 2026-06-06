<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Editar Turma</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card shadow-sm border-0">
                    <div class="card-header bg-warning text-dark p-3">
                        <h4 class="mb-0 fw-bold">Editar Dados da Turma</h4>
                    </div>
                    <div class="card-body p-4">
                        
                        <form action="editarTurma" method="POST">
                            <input type="hidden" name="id" value="${turma.id}">
                            
                            <div class="mb-3">
                                <label for="nome" class="form-label fw-bold text-secondary">Nome da Turma</label>
                                <input type="text" class="form-control form-control-lg" id="nome" name="nome" 
                                       value="${turma.nome}" required>
                            </div>
                            
                            <div class="mb-4">
                                <label for="codigo" class="form-label fw-bold text-secondary">Código da Turma</label>
                                <input type="text" class="form-control form-control-lg" id="codigo" name="codigo" 
                                       value="${turma.codigo}" required>
                            </div>
                            
                            <div class="d-flex justify-content-between pt-2">
                                <a href="turmas" class="btn btn-light border fw-bold px-4">Cancelar</a>
                                <button type="submit" class="btn btn-dark fw-bold px-4">Salvar Alterações</button>
                            </div>
                        </form>
                        
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>