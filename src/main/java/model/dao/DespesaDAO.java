package model.dao;

import model.Despesa;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DespesaDAO {

    public static boolean salvar(Despesa despesa) {
        String sql = "INSERT INTO despesas (data, descricao, valor, categoria) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setDate(1, Date.valueOf(despesa.getData()));
            stmt.setString(2, despesa.getDescricao());
            stmt.setDouble(3, despesa.getValor());
            stmt.setString(4, despesa.getCategoria());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        despesa.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }

            return false;

        } catch (SQLException e) {
            System.out.println("Erro ao salvar despesa: " + e.getMessage());
            return false;
        }
    }

    public static boolean atualizar(Despesa despesa) {
        String sql = "UPDATE despesas SET data = ?, descricao = ?, valor = ?, categoria = ? WHERE id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, Date.valueOf(despesa.getData()));
            stmt.setString(2, despesa.getDescricao());
            stmt.setDouble(3, despesa.getValor());
            stmt.setString(4, despesa.getCategoria());
            stmt.setInt(5, despesa.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar despesa: " + e.getMessage());
            return false;
        }
    }

    public static boolean excluir(int id) {
        String sql = "DELETE FROM despesas WHERE id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao excluir despesa: " + e.getMessage());
            return false;
        }
    }

    public static List<Despesa> listarPorPeriodo(LocalDate inicio, LocalDate fim) {
        List<Despesa> lista = new ArrayList<>();
        String sql = "SELECT * FROM despesas WHERE data BETWEEN ? AND ? ORDER BY data DESC";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, Date.valueOf(inicio));
            stmt.setDate(2, Date.valueOf(fim));

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                lista.add(new Despesa(
                        rs.getInt("id"),
                        rs.getDate("data").toLocalDate(),
                        rs.getString("descricao"),
                        rs.getDouble("valor"),
                        rs.getString("categoria")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar despesas por período: " + e.getMessage());
        }

        return lista;
    }

    public static double calcularTotalDespesasPeriodo(LocalDate inicio, LocalDate fim) {
        String sql = "SELECT COALESCE(SUM(valor), 0) as total FROM despesas WHERE data BETWEEN ? AND ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, Date.valueOf(inicio));
            stmt.setDate(2, Date.valueOf(fim));
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("total");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao calcular total período: " + e.getMessage());
        }

        return 0.0;
    }
}