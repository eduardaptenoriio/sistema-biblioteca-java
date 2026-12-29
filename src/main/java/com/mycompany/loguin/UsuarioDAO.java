package com.mycompany.loguin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public boolean salvar(String matricula, String nome, String email, String cpf, String senha, String perfil) {
        String sql = "INSERT INTO usuario (matricula, nome, email, cpf, senha_hash, perfil, status, tentativas_login) "
                   + "VALUES (?, ?, ?, ?, ?, ?, 'ATIVO', 0)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, matricula != null ? matricula.trim() : "");
            stmt.setString(2, nome != null ? nome.trim() : "");
            stmt.setString(3, email != null ? email.trim() : "");
            stmt.setString(4, cpf != null ? cpf.trim() : "");
            stmt.setString(5, Senha.gerarHash(senha != null ? senha.trim() : ""));
            stmt.setString(6, perfil != null ? perfil.trim().toUpperCase() : "BIBLIOTECARIO");

            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao salvar usuário: " + e.getMessage());
            return false;
        }
    }

    public Usuario buscarPorMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            return null;
        }

        String sql = "SELECT matricula, nome, email, cpf, senha_hash, perfil, status FROM usuario "
                   + "WHERE LOWER(TRIM(matricula)) = LOWER(?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, matricula.trim());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setMatricula(rs.getString("matricula"));
                    u.setNome(rs.getString("nome"));
                    u.setEmail(rs.getString("email"));
                    u.setCpf(rs.getString("cpf"));
                    u.setSenhaHash(rs.getString("senha_hash"));
                    u.setPerfil(rs.getString("perfil"));
                    u.setStatus(rs.getString("status"));
                    return u;
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar usuário: " + e.getMessage());
        }
        return null;
    }

    public boolean atualizar(String matricula, String nome, String email, String cpf, String senha, String perfil) {
        if (matricula == null || matricula.trim().isEmpty()) {
            return false;
        }

        boolean alterarSenha = senha != null && !senha.trim().isEmpty();

        String sql;
        if (alterarSenha) {
            sql = "UPDATE usuario SET nome = ?, email = ?, cpf = ?, senha_hash = ?, perfil = ? "
                + "WHERE LOWER(TRIM(matricula)) = LOWER(?)";
        } else {
            sql = "UPDATE usuario SET nome = ?, email = ?, cpf = ?, perfil = ? "
                + "WHERE LOWER(TRIM(matricula)) = LOWER(?)";
        }

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome != null ? nome.trim() : "");
            stmt.setString(2, email != null ? email.trim() : "");
            stmt.setString(3, cpf != null ? cpf.trim() : "");

            if (alterarSenha) {
                stmt.setString(4, Senha.gerarHash(senha.trim()));
                stmt.setString(5, perfil != null ? perfil.trim().toUpperCase() : "BIBLIOTECARIO");
                stmt.setString(6, matricula.trim());
            } else {
                stmt.setString(4, perfil != null ? perfil.trim().toUpperCase() : "BIBLIOTECARIO");
                stmt.setString(5, matricula.trim());
            }

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar usuário: " + e.getMessage());
            return false;
        }
    }

    public String autenticar(String login, String senha) {
        if (login == null || senha == null || login.trim().isEmpty() || senha.trim().isEmpty()) {
            return "CAMPOS_VAZIOS";
        }

        String loginLimpo = login.trim();
        String senhaLimpa = senha.trim();

        String sqlBusca = "SELECT matricula, senha_hash, perfil, status, tentativas_login FROM usuario "
                        + "WHERE LOWER(TRIM(matricula)) = LOWER(?) "
                        + "OR LOWER(TRIM(email)) = LOWER(?) "
                        + "OR LOWER(TRIM(cpf)) = LOWER(?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmtBusca = conn.prepareStatement(sqlBusca)) {

            stmtBusca.setString(1, loginLimpo);
            stmtBusca.setString(2, loginLimpo);
            stmtBusca.setString(3, loginLimpo);

            try (ResultSet rs = stmtBusca.executeQuery()) {
                if (!rs.next()) {
                    return "NOT_FOUND";
                }

                String matricula = rs.getString("matricula");
                String senhaBanco = rs.getString("senha_hash");
                String perfil = rs.getString("perfil");
                String status = rs.getString("status");
                int tentativas = rs.getInt("tentativas_login");

                if ("INATIVO".equalsIgnoreCase(status)) {
                    return "BLOQUEADO";
                }

                if (Senha.confere(senhaLimpa, senhaBanco)) {
                    resetarTentativas(conn, matricula);
                    return "OK:" + perfil;
                } else {
                    tentativas++;
                    if (tentativas >= 3) {
                        bloquearUsuario(conn, matricula);
                        return "BLOQUEADO_AGORA";
                    } else {
                        atualizarTentativas(conn, matricula, tentativas);
                        return "SENHA_INCORRETA:" + (3 - tentativas);
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao autenticar no banco: " + e.getMessage());
        }
        return "ERRO";
    }

    private void resetarTentativas(Connection conn, String matricula) throws SQLException {
        String sql = "UPDATE usuario SET tentativas_login = 0 WHERE matricula = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, matricula);
            stmt.executeUpdate();
        }
    }

    private void atualizarTentativas(Connection conn, String matricula, int tentativas) throws SQLException {
        String sql = "UPDATE usuario SET tentativas_login = ? WHERE matricula = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, tentativas);
            stmt.setString(2, matricula);
            stmt.executeUpdate();
        }
    }

    private void bloquearUsuario(Connection conn, String matricula) throws SQLException {
        String sql = "UPDATE usuario SET status = 'INATIVO', tentativas_login = 3 WHERE matricula = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, matricula);
            stmt.executeUpdate();
        }
    }
}