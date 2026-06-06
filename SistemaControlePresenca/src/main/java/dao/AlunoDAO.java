package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Aluno;
import model.Turma;
import utils.DBConnection;
import java.util.*;


public class AlunoDAO {

	//    public void salvar(Aluno aluno) throws SQLException {
	//  String sql = "INSERT INTO aluno (nome, matricula, ativo) VALUES (?, ?, ?)";
	//    try (Connection conn = DBConnection.getConnection();
	//         PreparedStatement stmt = conn.prepareStatement(sql)) {
	//        stmt.setString(1, aluno.getNome());
	//        stmt.setString(2, aluno.getMatricula());
	//        stmt.setBoolean(3, aluno.isAtivo());
	//        stmt.executeUpdate();
	//    }
	// }

	public void salvar(Aluno aluno) throws SQLException {
		String sql = "INSERT INTO aluno (nome, matricula, ativo, turma_id) VALUES (?, ?, ?, ?)";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, aluno.getNome());
			stmt.setString(2, aluno.getMatricula());
			stmt.setBoolean(3, aluno.isAtivo());

			if (aluno.getTurma() != null && aluno.getTurma().getId() > 0) {
				stmt.setInt(4, aluno.getTurma().getId());
			} else {
				stmt.setNull(4, Types.INTEGER);
			}

			stmt.executeUpdate();
		}
	}

	public List<Aluno> listarTodos() throws SQLException {
		List<Aluno> lista = new ArrayList<>();

		String sql = "SELECT a.*, t.nome as turma_nome, t.codigo as turma_codigo " +
				"FROM aluno a " +
				"LEFT JOIN turma t ON a.turma_id = t.id " +
				"ORDER BY a.nome ASC";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {
				Aluno aluno = new Aluno();
				aluno.setId(rs.getInt("id"));
				aluno.setNome(rs.getString("nome"));
				aluno.setMatricula(rs.getString("matricula"));
				aluno.setAtivo(rs.getBoolean("ativo"));

				int turmaId = rs.getInt("turma_id");
				if (!rs.wasNull()) {
					Turma turma = new Turma();
					turma.setId(turmaId);
					turma.setNome(rs.getString("turma_nome"));
					turma.setCodigo(rs.getString("turma_codigo"));
					aluno.setTurma(turma);
				}

				lista.add(aluno);
			}
		}
		return lista;
	}

	public List<Aluno> listarPorAula(int aulaId) throws SQLException {
		List<Aluno> lista = new ArrayList<>();
		String sql = "SELECT a.id, a.nome, a.matricula, p.presente " +
				"FROM aluno a " +
				"INNER JOIN presenca p ON a.id = p.aluno_id " +
				"WHERE p.aula_id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setInt(1, aulaId);
			try (ResultSet rs = stmt.executeQuery()) {
				for (;rs.next();) {
					Aluno a = new Aluno();
					a.setId(rs.getInt("id"));
					a.setNome(rs.getString("nome"));
					a.setMatricula(rs.getString("matricula"));
					a.setAtivo(rs.getBoolean("presente")); 
					lista.add(a);
				}
			}
		}
		return lista;
	}

	public Aluno buscarPorId(int id) throws SQLException {
		String sql = "SELECT a.*, t.nome as turma_nome, t.codigo as turma_codigo " +
				"FROM aluno a " +
				"LEFT JOIN turma t ON a.turma_id = t.id " +
				"WHERE a.id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setInt(1, id);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					Aluno aluno = new Aluno();
					aluno.setId(rs.getInt("id"));
					aluno.setNome(rs.getString("nome"));
					aluno.setMatricula(rs.getString("matricula"));
					aluno.setAtivo(rs.getBoolean("ativo"));

					int turmaId = rs.getInt("turma_id");
					if (!rs.wasNull()) {
						Turma turma = new Turma();
						turma.setId(turmaId);
						turma.setNome(rs.getString("turma_nome"));
						turma.setCodigo(rs.getString("turma_codigo"));
						aluno.setTurma(turma);
					}
					return aluno;
				}
			}
		}
		return null;
	}

	public List<Aluno> buscarPorTurma(int turmaId) throws SQLException {
		List<Aluno> lista = new ArrayList<>();
		String sql = "SELECT a.*, t.nome AS nome_turma, t.codigo AS codigo_turma " +
				"FROM aluno a " +
				"INNER JOIN turma t ON a.turma_id = t.id " +
				"WHERE a.turma_id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setInt(1, turmaId);
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					Aluno aluno = new Aluno();
					aluno.setId(rs.getInt("id"));
					aluno.setNome(rs.getString("nome"));
					aluno.setMatricula(rs.getString("matricula"));
					aluno.setAtivo(rs.getBoolean("ativo"));

					Turma t = new Turma();
					t.setId(turmaId);
					t.setNome(rs.getString("nome_turma"));
					t.setCodigo(rs.getString("codigo_turma"));
					aluno.setTurma(t);

					lista.add(aluno);
				}
			}
		}
		return lista;
	}

	public void atualizar(Aluno aluno) throws SQLException {
		String sql = "UPDATE aluno SET nome = ?, matricula = ?, ativo = ?, turma_id = ? WHERE id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, aluno.getNome());
			stmt.setString(2, aluno.getMatricula());
			stmt.setBoolean(3, aluno.isAtivo());

			if (aluno.getTurma() != null) {
				stmt.setInt(4, aluno.getTurma().getId());
			} else {
				stmt.setNull(4, Types.INTEGER);
			}

			stmt.setInt(5, aluno.getId());
			stmt.executeUpdate();
		}
	}

	public void excluir(int id) throws SQLException {
		try (Connection conn = DBConnection.getConnection()) {
			String sqlPresenca = "DELETE FROM presenca WHERE aluno_id = ?";
			try (PreparedStatement stmtPresenca = conn.prepareStatement(sqlPresenca)) {
				stmtPresenca.setInt(1, id);
				stmtPresenca.executeUpdate();
			}
			String sqlAluno = "DELETE FROM aluno WHERE id = ?";
			try (PreparedStatement stmtAluno = conn.prepareStatement(sqlAluno)) {
				stmtAluno.setInt(1, id);
				stmtAluno.executeUpdate();
			}
		}
	}
}