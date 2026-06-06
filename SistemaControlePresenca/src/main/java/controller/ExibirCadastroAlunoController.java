package controller;

import java.io.IOException;
import java.util.*;
import dao.TurmaDAO;
import model.Turma;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@WebServlet("/novoAluno")
public class ExibirCadastroAlunoController extends HttpServlet{

	private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            TurmaDAO turmaDAO = new TurmaDAO();
            
            List<Turma> turmas = turmaDAO.listarTodas();
            
            request.setAttribute("listaTurmas", turmas);
            
            request.getRequestDispatcher("cadastro_aluno.jsp").forward(request, response);
            
        } catch (Exception e) {
            System.out.println("Erro ao carregar as turmas para o cadastro");
            e.printStackTrace();
            
            // Caso de erro volta para a listagem para nao travar em uma tela branca
            response.sendRedirect("listarAlunos");
        }
    }
}