package controller;

import java.io.IOException;
import java.util.List;
import dao.TurmaDAO;
import model.Turma;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/turmas")
public class TurmaController extends HttpServlet {
    private static final long serialVersionUID = 1L;


    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            TurmaDAO turmaDAO = new TurmaDAO();
            List<Turma> turmas = turmaDAO.listarTodas();
            
            request.setAttribute("listaTurmas", turmas);
            request.getRequestDispatcher("lista_turmas.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String nome = request.getParameter("nome");
            String codigo = request.getParameter("codigo");
            
            Turma novaTurma = new Turma();
            novaTurma.setNome(nome);
            novaTurma.setCodigo(codigo);
            
            TurmaDAO turmaDAO = new TurmaDAO();
            turmaDAO.cadastrar(novaTurma);
            
            response.sendRedirect("turmas");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}