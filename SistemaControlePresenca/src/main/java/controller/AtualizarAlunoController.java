package controller;

import java.io.IOException;
import java.util.*;
import dao.AlunoDAO;
import model.Aluno;
import model.Turma;
import dao.TurmaDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/atualizarAluno")
public class AtualizarAlunoController extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    try {
	        int id = Integer.parseInt(request.getParameter("id"));
	        
	        AlunoDAO alunoDAO = new AlunoDAO();
	        Aluno aluno = alunoDAO.buscarPorId(id);

	        TurmaDAO turmaDAO = new TurmaDAO();
	        List<Turma> turmas = turmaDAO.listarTodas();
	        
	        request.setAttribute("aluno", aluno);
	        request.setAttribute("listaTurmas", turmas);
	        request.getRequestDispatcher("editar_aluno.jsp").forward(request, response);
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	        response.sendRedirect("listarAlunos");
	    }
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    request.setCharacterEncoding("UTF-8");
	    
	    try {
	        int id = Integer.parseInt(request.getParameter("id"));
	        String nome = request.getParameter("nome");
	        String matricula = request.getParameter("matricula");
	        
	        boolean ativo = request.getParameter("ativo") != null; 
	        
	        String turmaIdParam = request.getParameter("turma_id");

	        Aluno aluno = new Aluno();
	        aluno.setId(id);
	        aluno.setNome(nome);
	        aluno.setMatricula(matricula);
	        aluno.setAtivo(ativo);

	        if (turmaIdParam != null && !turmaIdParam.isEmpty()) {
	            Turma turma = new Turma();
	            turma.setId(Integer.parseInt(turmaIdParam));
	            aluno.setTurma(turma);
	        } else {
	            aluno.setTurma(null);
	        }

	        AlunoDAO alunoDAO = new AlunoDAO();
	        alunoDAO.atualizar(aluno);

	        response.sendRedirect("listarAlunos");

	    } catch (Exception e) {
	        e.printStackTrace();
	        response.sendRedirect("listarAlunos");
	    }
	}
}