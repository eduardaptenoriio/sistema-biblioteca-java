package com.mycompany.loguin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReservaDAO {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Conta reservas ativas e dentro do prazo de 24h (RF004: limite máximo de 2 por aluno)
    public int contarReservasAtivas(String matriculaAluno) {
        String sql = "SELECT COUNT(*) FROM reserva WHERE matricula_aluno = ? AND status_reserva = 'ATIVA' AND datetime(data_expiracao) > datetime('now', 'localtime')";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, matriculaAluno);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Registra a reserva no banco SQLite
    public boolean salvarReserva(Reserva reserva) {
        String sql = "INSERT INTO reserva (codigo_voucher, data_reserva, data_expiracao, status_reserva, matricula_aluno, isbn_livro) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, reserva.getCodigoVoucher());
            stmt.setString(2, reserva.getDataReserva().format(FORMATTER));
            stmt.setString(3, reserva.getDataExpiracao().format(FORMATTER));
            stmt.setString(4, reserva.getStatusReserva());
            stmt.setLong(5, reserva.getMatriculaAluno());
            stmt.setString(6, reserva.getIsbnLivro());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Busca reserva por código de voucher para consulta no balcão do bibliotecário (RF005)
    // Só retorna reservas ATIVAS e dentro do prazo de validade
    public Reserva buscarPorVoucher(String voucher) {
        String sql = "SELECT * FROM reserva WHERE codigo_voucher = ? AND status_reserva = 'ATIVA' "
                   + "AND datetime(data_expiracao) > datetime('now', 'localtime')";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, voucher);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Reserva res = new Reserva();
                res.setIdReserva(rs.getInt("id_reserva"));
                res.setCodigoVoucher(rs.getString("codigo_voucher"));
                res.setDataReserva(LocalDateTime.parse(rs.getString("data_reserva"), FORMATTER));
                res.setDataExpiracao(LocalDateTime.parse(rs.getString("data_expiracao"), FORMATTER));
                res.setStatusReserva(rs.getString("status_reserva"));
                res.setMatriculaAluno(rs.getLong("matricula_aluno"));
                res.setIsbnLivro(rs.getString("isbn_livro"));
                return res;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Atualiza o status da reserva (ex: para "CONCLUIDA" após virar empréstimo,
    // ou "EXPIRADA" ao vencer o prazo de 24h)
    public boolean atualizarStatus(int idReserva, String novoStatus) {
        String sql = "UPDATE reserva SET status_reserva = ? WHERE id_reserva = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, novoStatus);
            stmt.setInt(2, idReserva);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}