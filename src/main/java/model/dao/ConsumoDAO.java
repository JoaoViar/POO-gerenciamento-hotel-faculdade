package model.dao;

import model.Consumo;
import java.sql.*;
import java.time.LocalDate;

public class ConsumoDAO {

    public static Consumo buscarPorApartamentoEData(int apartamento, LocalDate data) {
        String sql = "SELECT * FROM consumo WHERE apartamento = ? AND data_consumo = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, apartamento);
            stmt.setDate(2, Date.valueOf(data));

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Consumo(
                        rs.getInt("id"),
                        rs.getInt("apartamento"),
                        rs.getDate("data_consumo").toLocalDate(),
                        rs.getInt("refrigerante"),
                        rs.getInt("agua_com_gas"),
                        rs.getInt("agua_sem_gas"),
                        rs.getInt("cerveja"),
                        rs.getInt("waffer"),
                        rs.getInt("bolacha"),
                        rs.getInt("salgadinho"),
                        rs.getDouble("total")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar consumo: " + e.getMessage());
        }

        return null;
    }

    public static boolean salvar(Consumo consumo) {

        consumo.calcularTotal();

        Consumo existente = buscarPorApartamentoEData(
                consumo.getApartamento(),
                consumo.getDataConsumo()
        );

        if (existente != null) {
            consumo.setId(existente.getId());
            return atualizar(consumo);
        } else {
            return inserir(consumo);
        }
    }

    public static double buscarTotalPorApartamentoEData(int apartamento, LocalDate data) {
        String sql = "SELECT COALESCE(SUM(total), 0) as total_dia FROM consumo WHERE apartamento = ? AND data_consumo = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, apartamento);
            stmt.setDate(2, Date.valueOf(data));

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total_dia");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar total: " + e.getMessage());
        }

        return 0.0;
    }

    public static double calcularTotalConsumoReserva(int apartamento, LocalDate dataEntrada, LocalDate dataSaida) {
        String sql = "SELECT COALESCE(SUM(total), 0) as total_periodo FROM consumo " +
                "WHERE apartamento = ? AND data_consumo >= ? AND data_consumo < ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, apartamento);
            stmt.setDate(2, Date.valueOf(dataEntrada));
            stmt.setDate(3, Date.valueOf(dataSaida));

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total_periodo");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao calcular consumo período: " + e.getMessage());
        }

        return 0.0;
    }

    private static boolean inserir(Consumo consumo) {
        String sql = "INSERT INTO consumo (apartamento, data_consumo, refrigerante, agua_com_gas, " +
                "agua_sem_gas, cerveja, waffer, bolacha, salgadinho, total) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, consumo.getApartamento());
            stmt.setDate(2, Date.valueOf(consumo.getDataConsumo()));
            stmt.setInt(3, consumo.getRefrigerante());
            stmt.setInt(4, consumo.getAguaComGas());
            stmt.setInt(5, consumo.getAguaSemGas());
            stmt.setInt(6, consumo.getCerveja());
            stmt.setInt(7, consumo.getWaffer());
            stmt.setInt(8, consumo.getBolacha());
            stmt.setInt(9, consumo.getSalgadinho());
            stmt.setDouble(10, consumo.getTotal());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        consumo.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }

            return false;

        } catch (SQLException e) {
            System.out.println("Erro ao inserir consumo: " + e.getMessage());
            return false;
        }
    }

    private static boolean atualizar(Consumo consumo) {
        String sql = "UPDATE consumo SET refrigerante = ?, agua_com_gas = ?, agua_sem_gas = ?, " +
                "cerveja = ?, waffer = ?, bolacha = ?, salgadinho = ?, total = ? WHERE id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, consumo.getRefrigerante());
            stmt.setInt(2, consumo.getAguaComGas());
            stmt.setInt(3, consumo.getAguaSemGas());
            stmt.setInt(4, consumo.getCerveja());
            stmt.setInt(5, consumo.getWaffer());
            stmt.setInt(6, consumo.getBolacha());
            stmt.setInt(7, consumo.getSalgadinho());
            stmt.setDouble(8, consumo.getTotal());
            stmt.setInt(9, consumo.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar consumo: " + e.getMessage());
            return false;
        }
    }
}