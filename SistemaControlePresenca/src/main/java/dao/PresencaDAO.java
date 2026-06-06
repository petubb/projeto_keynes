package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import model.*;
import utils.DBConnection;

public class PresencaDAO {

    public void salvarPresenca(Presenca presenca) throws SQLException {
        String sql = "INSERT INTO presenca (aluno_id, aula_id, presente) VALUES (?, ?, ?) "
                   + "ON DUPLICATE KEY UPDATE presente = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, presenca.getAlunoId());
            stmt.setInt(2, presenca.getAulaId());
            stmt.setBoolean(3, presenca.isPresente());
            
            //da pra usar o values e só passar a presenca la dentro se par
            stmt.setBoolean(4, presenca.isPresente());
            stmt.executeUpdate();
        }
    }
    
    public List<RelatorioFrequencia> gerarRelatorioGeral() throws SQLException {
        List<RelatorioFrequencia> lista = new ArrayList<>();
        
        String sql = "SELECT a.matricula, a.nome, " +
                     "COUNT(p.aula_id) as total_aulas, " +
                     "SUM(CASE WHEN p.presente = true THEN 1 ELSE 0 END) as total_presencas " +
                     "FROM aluno a " +
                     //left join pq mesmo se o aluno nao tiver assistido aula é pra trazer ele 
                     "LEFT JOIN presenca p ON a.id = p.aluno_id " +
                     "GROUP BY a.id, a.matricula, a.nome " +
                     "ORDER BY a.nome";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            for (;rs.next();) {
                RelatorioFrequencia rel = new RelatorioFrequencia();
                rel.setMatricula(rs.getString("matricula"));
                rel.setNome(rs.getString("nome"));
                
                int totalAulas = rs.getInt("total_aulas");
                int totalPresencas = rs.getInt("total_presencas");
                
                rel.setTotalAulas(totalAulas);
                rel.setTotalPresencas(totalPresencas);
                
                double percentual = 0.0;
                if (totalAulas > 0) {
                    percentual = ((double) totalPresencas / totalAulas) * 100;
                }
                rel.setPercentual(Math.round(percentual * 100.0) / 100.0); 
                
                lista.add(rel);
            }
        }
        return lista;
    }
}