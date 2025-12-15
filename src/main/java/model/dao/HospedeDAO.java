package model.dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Hospede;

import java.sql.*;

public class HospedeDAO {

    // INSERIR hóspede
    public static boolean salvar(Hospede hospede) {
        String sql = "INSERT INTO hospedes (nome, cpf, rg, telefone, endereco, data_nascimento) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, hospede.getNome());
            stmt.setString(2, hospede.getCpf());
            stmt.setString(3, hospede.getRg());
            stmt.setString(4, hospede.getTelefone());
            stmt.setString(5, hospede.getEndereco());
            stmt.setDate(6, Date.valueOf(hospede.getDataNascimento()));

            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        hospede.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }

            return false;

        } catch (SQLException e) {
            System.out.println("Erro ao salvar hóspede: " + e.getMessage());
            return false;
        }
    }

    // ATUALIZAR hóspede
    public static boolean atualizar(Hospede hospede) {
        String sql = "UPDATE hospedes SET nome = ?, cpf = ?, rg = ?, telefone = ?, " +
                "endereco = ?, data_nascimento = ? WHERE id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, hospede.getNome());
            stmt.setString(2, hospede.getCpf());
            stmt.setString(3, hospede.getRg());
            stmt.setString(4, hospede.getTelefone());
            stmt.setString(5, hospede.getEndereco());
            stmt.setDate(6, Date.valueOf(hospede.getDataNascimento()));
            stmt.setInt(7, hospede.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar hóspede: " + e.getMessage());
            return false;
        }
    }

    public static boolean excluir(int id) {
        String sql = "DELETE FROM hospedes WHERE id = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao excluir hóspede: " + e.getMessage());
            return false;
        }
    }

    public static ObservableList<Hospede> listarObservable() {
        ObservableList<Hospede> lista = FXCollections.observableArrayList();
        String sql = "SELECT * FROM hospedes ORDER BY nome";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Hospede(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("rg"),
                        rs.getString("telefone"),
                        rs.getString("endereco"),
                        rs.getDate("data_nascimento").toLocalDate()
                ));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar hóspedes: " + e.getMessage());
        }

        return lista;
    }
}