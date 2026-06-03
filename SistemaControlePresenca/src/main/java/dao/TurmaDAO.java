package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Turma;
import utils.DBConnection; 

public class TurmaDAO {
	
	public void cadastrar(model.Turma turma) throws SQLException {
	    String sql = "INSERT INTO turma (nome, codigo) VALUES (?, ?)";
	    
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {
	        
	        stmt.setString(1, turma.getNome());
	        stmt.setString(2, turma.getCodigo());
	        
	        stmt.executeUpdate();
	    }
	}
	
    public List<Turma> listarTodas() throws SQLException {
        List<Turma> turmas = new ArrayList<>();
        String sql = "SELECT * FROM turma ORDER BY nome";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Turma turma = new Turma();
                turma.setId(rs.getInt("id"));
                turma.setNome(rs.getString("nome"));
                turma.setCodigo(rs.getString("codigo"));
                turmas.add(turma);
            }
        }
        return turmas;
    }

    public Turma buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM turma WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Turma turma = new Turma();
                    turma.setId(rs.getInt("id"));
                    turma.setNome(rs.getString("nome"));
                    turma.setCodigo(rs.getString("codigo"));
                    return turma;
                }
            }
        }
        return null;
    }
    
    public void atualizar(Turma turma) throws SQLException {
        String sql = "UPDATE turma SET nome = ?, codigo = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, turma.getNome());
            stmt.setString(2, turma.getCodigo());
            stmt.setInt(3, turma.getId());
            
            stmt.executeUpdate();
        }
    }
}