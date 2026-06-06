package controller;

import java.io.IOException;
import java.util.List;
import dao.AlunoDAO;
import model.Aluno;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/listarAlunos")
public class AlunoController extends HttpServlet {
//	private AlunoDAO dao = new AlunoDAO();

//	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
//			throws ServletException, IOException {
//		try {
//			List<Aluno> lista = dao.listarTodos();
//			request.setAttribute("lista", lista);
//			request.getRequestDispatcher("lista_alunos.jsp").forward(request, response);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
	        AlunoDAO alunoDAO = new dao.AlunoDAO();
	        List<Aluno> alunos = alunoDAO.listarTodos();
	        
	        request.setAttribute("listaAlunos", alunos);
	        request.getRequestDispatcher("lista_alunos.jsp").forward(request, response);
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String nome = request.getParameter("nome");
            String matricula = request.getParameter("matricula");
            String turmaIdStr = request.getParameter("turma_id");
            
            model.Aluno aluno = new model.Aluno();
            aluno.setNome(nome);
            aluno.setMatricula(matricula);
            aluno.setAtivo(true);
            
            // se o usuário selecionou uma turma criamos o objeto turma e colocamos no Aluno
            if (turmaIdStr != null && !turmaIdStr.isEmpty()) {
                model.Turma turma = new model.Turma();
                turma.setId(Integer.parseInt(turmaIdStr));
                aluno.setTurma(turma);
            }
            
            dao.AlunoDAO alunoDAO = new dao.AlunoDAO();
            alunoDAO.salvar(aluno);
            
            response.sendRedirect("listarAlunos");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}