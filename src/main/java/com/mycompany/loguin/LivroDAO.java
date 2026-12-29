package com.mycompany.loguin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO {

    public boolean salvar(String titulo, String autor, String isbn, int quantidade, String editora, String categoria, String linkCapa) {
        String sql = "INSERT INTO livro (titulo, autor, isbn, quantidade, editora, categoria, link_capa) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            stmt.setString(2, autor);
            stmt.setString(3, isbn);
            stmt.setInt(4, quantidade);
            stmt.setString(5, editora);
            stmt.setString(6, categoria);
            stmt.setString(7, linkCapa);

            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao salvar livro no SQLite: " + e.getMessage());
            return false;
        }
    }

    public List<Livro> listarLivros() {
        List<Livro> lista = new ArrayList<>();
        String sql = "SELECT * FROM livro";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Livro livro = new Livro(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("isbn"),
                    rs.getInt("quantidade"),
                    rs.getString("editora"),
                    rs.getString("categoria"),
                    rs.getString("link_capa")
                );
                lista.add(livro);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar livros: " + e.getMessage());
        }
        return lista;
    }

    public List<Livro> buscarLivrosDisponiveis(String termo) {
        List<Livro> lista = new ArrayList<>();
        String sql = "SELECT * FROM livro WHERE (titulo LIKE ? OR autor LIKE ? OR categoria LIKE ?) AND quantidade > 0";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String filtro = "%" + termo + "%";
            stmt.setString(1, filtro);
            stmt.setString(2, filtro);
            stmt.setString(3, filtro);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Livro livro = new Livro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("isbn"),
                        rs.getInt("quantidade"),
                        rs.getString("editora"),
                        rs.getString("categoria"),
                        rs.getString("link_capa")
                    );
                    lista.add(livro);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar livros: " + e.getMessage());
        }
        return lista;
    }
    public Livro buscarPorIsbn(String isbn) {
    String sql = "SELECT * FROM livro WHERE isbn = ?";

    try (Connection conn = Conexao.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, isbn);

        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return new Livro(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("isbn"),
                    rs.getInt("quantidade"),
                    rs.getString("editora"),
                    rs.getString("categoria"),
                    rs.getString("link_capa")
                );
            }
        }
    } catch (SQLException e) {
        System.out.println("Erro ao buscar livro por ISBN: " + e.getMessage());
    }
    return null;
}

    public Livro buscarPorIdOuTitulo(String termo) {
        String sql = "SELECT * FROM livro WHERE CAST(id AS TEXT) = ? OR LOWER(titulo) LIKE LOWER(?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, termo.trim());
            stmt.setString(2, "%" + termo.trim() + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Livro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("isbn"),
                        rs.getInt("quantidade"),
                        rs.getString("editora"),
                        rs.getString("categoria"),
                        rs.getString("link_capa")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar livro por ID/Título: " + e.getMessage());
        }
        return null;
    }

    public boolean atualizar(Livro livro) {
        String sql = "UPDATE livro SET titulo = ?, autor = ?, editora = ?, quantidade = ?, categoria = ?, link_capa = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getEditora());
            stmt.setInt(4, livro.getQuantidade());
            stmt.setString(5, livro.getCategoria());
            stmt.setString(6, livro.getLinkCapa());
            stmt.setInt(7, livro.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar livro: " + e.getMessage());
            return false;
        }
    }

    boolean registrarDevolucao(String matricula, String tombo, boolean danificado) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    boolean confirmarRetirada(String matricula, String tombo) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}