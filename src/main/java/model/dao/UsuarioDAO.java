package model.dao;

import model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UsuarioDAO {

    public boolean cadastrarUsuario(Usuario usuario) {

        //Inserção
        String sql = "INSERT INTO usuarios (nome, email, senha, senha_hotel) VALUES (?, ?, ?, ?)";

        //Prepara conexão
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            stmt.setString(4, "HOTEL123");

            //Inserção
            stmt.executeUpdate();
            return true;

            //Tratamento caso banco falhe
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar usuário: " + e.getMessage());
            return false;
        }
    }

    public boolean verificarLogin(String email, String senha) {
        //Busca usucario coo email e a senha correspondente
        String sql = "SELECT * FROM usuarios WHERE email = ? AND senha = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, senha);

            // Retorna se encontrou um valor correspondente
            return stmt.executeQuery().next();

        } catch (SQLException e) {
            System.out.println("Erro ao verificar login: " + e.getMessage());
            return false;
        }
    }
}