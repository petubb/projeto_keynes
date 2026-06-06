package controller;

import java.io.IOException;
import java.util.List;
import dao.AlunoDAO;
import model.Aluno;
import dao.TurmaDAO;
import model.Turma;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/alunosDaTurma")
public class AlunosDaTurmaController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    
    	try {
    		int turmaId = Integer.parseInt(request.getParameter("id"));
    		
    		TurmaDAO turmaDAO = new TurmaDAO();
            Turma turma = turmaDAO.buscarPorId(turmaId);
            request.setAttribute("turma", turma);
            
            
            AlunoDAO alunoDAO = new AlunoDAO();
            List<Aluno> alunosFiltrados = alunoDAO.buscarPorTurma(turmaId);
            
            // passa a lista para a pag de exibicao
            request.setAttribute("listaAlunosFiltrados", alunosFiltrados);
            request.getRequestDispatcher("alunos_da_turma.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("turmas");
        }
    }
}