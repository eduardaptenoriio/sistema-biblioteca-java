package com.mycompany.loguin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {
    
    private static final String URL = "jdbc:sqlite:biblioteca.db"; 

    public static Connection getConexao() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection(URL);
            
            criarTabela(conn);
            inserirAdminPadrao(conn);
            
            return conn;
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC do SQLite não encontrado!", e);
        }
    }

    // Alias de compatibilidade para os outros DAOs do projeto
    public static Connection conectar() throws SQLException {
        return getConexao();
    }

    private static void criarTabela(Connection conn) {
        String sqlUsuario = "CREATE TABLE IF NOT EXISTS usuario ("
                          + "matricula TEXT PRIMARY KEY, "
                          + "nome TEXT NOT NULL, "
                          + "email TEXT UNIQUE NOT NULL, "
                          + "cpf TEXT UNIQUE NOT NULL, "
                          + "senha_hash TEXT NOT NULL, "
                          + "perfil TEXT NOT NULL, "
                          + "status TEXT NOT NULL DEFAULT 'ATIVO', "
                          + "tentativas_login INTEGER NOT NULL DEFAULT 0, "
                          + "data_cadastro DATETIME DEFAULT CURRENT_TIMESTAMP"
                          + ");";

        String sqlLivro = "CREATE TABLE IF NOT EXISTS livro ("
                        + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                        + "titulo TEXT NOT NULL, "
                        + "autor TEXT NOT NULL, "
                        + "isbn TEXT UNIQUE NOT NULL, "
                        + "quantidade INTEGER NOT NULL, "
                        + "editora TEXT, "
                        + "categoria TEXT, "
                        + "link_capa TEXT"
                        + ");";

        String sqlReserva = "CREATE TABLE IF NOT EXISTS reserva ("
                          + "id_reserva INTEGER PRIMARY KEY AUTOINCREMENT, "
                          + "codigo_voucher TEXT NOT NULL UNIQUE, "
                          + "data_reserva DATETIME NOT NULL, "
                          + "data_expiracao DATETIME NOT NULL, "
                          + "status_reserva TEXT NOT NULL DEFAULT 'ATIVA', "
                          + "matricula_aluno TEXT NOT NULL, "
                          + "isbn_livro TEXT NOT NULL"
                          + ");";

        String sqlEmprestimo = "CREATE TABLE IF NOT EXISTS emprestimos ("
                             + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                             + "id_usuario INTEGER NOT NULL, "
                             + "id_livro INTEGER NOT NULL, "
                             + "data_emprestimo TEXT NOT NULL, "
                             + "data_devolucao TEXT NOT NULL, "
                             + "status TEXT DEFAULT 'ATIVO'"
                             + ");";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sqlUsuario);
            stmt.execute(sqlLivro);
            stmt.execute(sqlReserva);
            stmt.execute(sqlEmprestimo);
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabelas no SQLite: " + e.getMessage());
        }
    }

    private static void inserirAdminPadrao(Connection conn) {
        String sqlAdmin = "INSERT OR IGNORE INTO usuario (matricula, nome, email, cpf, senha_hash, perfil, status) "
                        + "VALUES ('0000000000', 'Administrador', 'admin@biblioteca.local', '00000000000', "
                        + "?, 'BIBLIOTECARIO', 'ATIVO');";
        try (PreparedStatement stmt = conn.prepareStatement(sqlAdmin)) {
            // Senha de demonstração, informada no README
            stmt.setString(1, Senha.gerarHash("admin123"));
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao inserir admin no SQLite: " + e.getMessage());
        }
    }
}