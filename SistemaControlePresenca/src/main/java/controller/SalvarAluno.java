package controller;

import java.io.IOException;
import dao.AlunoDAO;
import model.Aluno;
import model.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/salvarAluno")
public class SalvarAluno extends HttpServlet {
	private AlunoDAO dao = new AlunoDAO();

	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {

		String turmaIdParam = request.getParameter("turma_id");

		Aluno aluno = new Aluno();
		String nome = request.getParameter("nome");
		String matricula = request.getParameter("matricula");


		aluno.setNome(nome);

		if(!matricula.matches("[0-9]{1,12}")){
			HttpSession session = request.getSession();
			session.setAttribute("erroMatricula", "Somente numeros matricula!");
			response.sendRedirect("cadastro_aluno.jsp");
		} else {
			aluno.setMatricula(matricula);
		}

		aluno.setAtivo(true);

		if (turmaIdParam != null && !turmaIdParam.isEmpty()) {
			Turma t = new Turma();
			t.setId(Integer.parseInt(turmaIdParam));
			aluno.setTurma(t);
		}

		try {
			dao.salvar(aluno);

			response.sendRedirect("listarAlunos");
		} catch (Exception e) {
			e.printStackTrace();
			response.getWriter().println("Erro ao salvar: " + e.getMessage());
		}
	}
}