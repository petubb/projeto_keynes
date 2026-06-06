package controller;

import model.Turma;
import dao.TurmaDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editarTurma")
public class EditarTurmaController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            TurmaDAO turmaDAO = new TurmaDAO();
            Turma turma = turmaDAO.buscarPorId(id);
            
            request.setAttribute("turma", turma);
            request.getRequestDispatcher("editar_turma.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("turmas");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String nome = request.getParameter("nome");
            String codigo = request.getParameter("codigo");
            
            Turma turmaAlterada = new Turma();
            turmaAlterada.setId(id);
            turmaAlterada.setNome(nome);
            turmaAlterada.setCodigo(codigo);
            
            TurmaDAO turmaDAO = new TurmaDAO();
            turmaDAO.atualizar(turmaAlterada);
            
            response.sendRedirect("turmas");
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("turmas");
        }
    }
}