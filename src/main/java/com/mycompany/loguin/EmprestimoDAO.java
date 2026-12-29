package com.mycompany.loguin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoDAO {

    public static class EmprestimoItem {
        private int idEmprestimo;
        private String tituloLivro;
        private String caminhoFoto;
        private String dataDevolucao;

        public EmprestimoItem(int idEmprestimo, String tituloLivro, String caminhoFoto, String dataDevolucao) {
            this.idEmprestimo = idEmprestimo;
            this.tituloLivro = tituloLivro;
            this.caminhoFoto = caminhoFoto;
            this.dataDevolucao = dataDevolucao;
        }

        public int getIdEmprestimo() { return idEmprestimo; }
        public String getTituloLivro() { return tituloLivro; }
        public String getCaminhoFoto() { return caminhoFoto; }
        public String getDataDevolucao() { return dataDevolucao; }
    }

    // Usado pelo BalcaoRetirada.java
    public boolean registrarEmprestimo(Emprestimo emp) {
        String sql = "INSERT INTO emprestimos (id_usuario, id_livro, data_emprestimo, data_devolucao, status) " +
                     "VALUES (?, ?, date('now'), date('now', '+14 days'), 'ATIVO')";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, emp.getIdAluno()); // era setInt
            stmt.setInt(2, emp.getIdLivro());
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao registrar empréstimo: " + e.getMessage());
            return false;
        }
    }

    // Usado pelo Devolucao.java
    public boolean registrarDevolucao(int idEmprestimo, int idUsuario) {
        String sql = "UPDATE emprestimos SET status = 'DEVOLVIDO' WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idEmprestimo);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao registrar devolução: " + e.getMessage());
            return false;
        }
    }

    // Usado pela tela MeusEmprestimos.java
    public boolean renovarEmprestimo(int idEmprestimo) {
        String sql = "UPDATE emprestimos SET data_devolucao = date(data_devolucao, '+14 days') WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idEmprestimo);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao renovar empréstimo: " + e.getMessage());
            return false;
        }
    }

    // Lista até 6 empréstimos ativos para a tela do aluno
   public List<EmprestimoItem> listarEmprestimosDoAluno(long idAluno) {   // era int
   

        List<EmprestimoItem> lista = new ArrayList<>();
        String sql = "SELECT e.id, l.titulo, l.link_capa, e.data_devolucao " +
                     "FROM emprestimos e " +
                     "JOIN livro l ON e.id_livro = l.id " +
                     "WHERE e.id_usuario = ? AND e.status = 'ATIVO' LIMIT 6";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
    stmt.setLong(1, idAluno);   // era setInt
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new EmprestimoItem(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("link_capa"),
                    rs.getString("data_devolucao")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar empréstimos: " + e.getMessage());
        }
        return lista;
    }
}