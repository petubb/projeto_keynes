package controller;

import java.io.IOException;
import java.util.List;
import dao.PresencaDAO;
import model.RelatorioFrequencia;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/relatorioGeral")
public class RelatorioGeralController extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            List<RelatorioFrequencia> listaGeral = new PresencaDAO().gerarRelatorioGeral();
            request.setAttribute("listaGeral", listaGeral);
            request.getRequestDispatcher("relatorio_geral.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}