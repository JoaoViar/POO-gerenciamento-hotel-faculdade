package model.dao;

import model.Reserva;
import java.sql.*;
import java.time.LocalDate;

public class ReservaDAO {

    public static boolean inserir(Reserva reserva) {
        String sql = "INSERT INTO reservas (apartamento, responsavel, telefone, quant_hospedes, " +
                "preco_por_hospede, total_base, observacoes, data_entrada, data_saida, total_consumo, total_geral) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao();                           // Pega os ids para depois
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, reserva.getApartamento());
            stmt.setString(2, reserva.getResponsavel());
            stmt.setString(3, reserva.getTelefone());
            stmt.setInt(4, reserva.getQuantHospedes());
            stmt.setDouble(5, reserva.getPrecoPorHospede());
            stmt.setDouble(6, reserva.getTotalBase());
            stmt.setString(7, reserva.getObservacoes());
            stmt.setDate(8, Date.valueOf(reserva.getDataEntrada()));
            stmt.setDate(9, Date.valueOf(reserva.getDataSaida()));
            stmt.setDouble(10, reserva.getTotalConsumo());
            stmt.setDouble(11, reserva.getTotalGeral());

            int affectedRows = stmt.executeUpdate();

            // Linha afetada ou não
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        // Seta o id criado pelo banco no objeto java
                        reserva.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }

            return false;

        } catch (SQLException e) {
            System.out.println("Erro ao salvar reserva: " + e.getMessage());
            return false;
        }
    }

    public static Reserva buscarReservaPorApartamentoEData(int apartamento, LocalDate data) {
        String sql = "SELECT * FROM reservas WHERE apartamento = ? " +
                "AND data_entrada <= ? " +
                "AND data_saida > ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, apartamento);
            stmt.setDate(2, Date.valueOf(data));
            stmt.setDate(3, Date.valueOf(data));

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return criarReservaFromResultSet(rs);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar reserva: " + e.getMessage());
        }

        return null;
    }

    public static Reserva buscarPorId(int id) {
        String sql = "SELECT * FROM reservas WHERE id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return criarReservaFromResultSet(rs);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar reserva por ID: " + e.getMessage());
        }

        return null;
    }

    public static boolean atualizar(Reserva reserva) {
        String sql = "UPDATE reservas SET apartamento = ?, responsavel = ?, telefone = ?, " +
                "quant_hospedes = ?, preco_por_hospede = ?, total_base = ?, observacoes = ?, " +
                "data_entrada = ?, data_saida = ?, total_consumo = ?, total_geral = ? " +
                "WHERE id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, reserva.getApartamento());
            stmt.setString(2, reserva.getResponsavel());
            stmt.setString(3, reserva.getTelefone());
            stmt.setInt(4, reserva.getQuantHospedes());
            stmt.setDouble(5, reserva.getPrecoPorHospede());
            stmt.setDouble(6, reserva.getTotalBase());
            stmt.setString(7, reserva.getObservacoes());
            stmt.setDate(8, Date.valueOf(reserva.getDataEntrada()));
            stmt.setDate(9, Date.valueOf(reserva.getDataSaida()));
            stmt.setDouble(10, reserva.getTotalConsumo());
            stmt.setDouble(11, reserva.getTotalGeral());
            stmt.setInt(12, reserva.getId());

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar reserva: " + e.getMessage());
            return false;
        }
    }

    public static boolean atualizarTotalConsumo(int idReserva, double totalConsumo) {
        String sql = "UPDATE reservas SET total_consumo = ?, total_geral = total_base + ? WHERE id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, totalConsumo);
            stmt.setDouble(2, totalConsumo);
            stmt.setInt(3, idReserva);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar total consumo: " + e.getMessage());
            return false;
        }
    }

    public static boolean excluir(int id) {
        String sql = "DELETE FROM reservas WHERE id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao excluir reserva: " + e.getMessage());
            return false;
        }
    }

    private static Reserva criarReservaFromResultSet(ResultSet rs) throws SQLException {
        Reserva reserva = new Reserva();

        reserva.setId(rs.getInt("id"));
        reserva.setApartamento(rs.getInt("apartamento"));
        reserva.setResponsavel(rs.getString("responsavel"));
        reserva.setTelefone(rs.getString("telefone"));
        reserva.setQuantHospedes(rs.getInt("quant_hospedes"));
        reserva.setPrecoPorHospede(rs.getDouble("preco_por_hospede"));
        reserva.setTotalBase(rs.getDouble("total_base"));
        reserva.setObservacoes(rs.getString("observacoes"));
        reserva.setDataEntrada(rs.getDate("data_entrada").toLocalDate());
        reserva.setDataSaida(rs.getDate("data_saida").toLocalDate());
        reserva.setTotalConsumo(rs.getDouble("total_consumo"));
        reserva.setTotalGeral(rs.getDouble("total_geral"));

        return reserva;
    }
}