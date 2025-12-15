package controller;

import javafx.scene.Node;
import model.dao.UsuarioDAO;
import model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CadastroController {

    @FXML
    private TextField Nome;
    @FXML
    private TextField Email;
    @FXML
    private PasswordField Senha;
    @FXML
    private PasswordField SenhaHotel;

    private final String SENHA_HOTEL = "HOTEL123";
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    private void voltarLogin(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    void cadastrarUsuario(ActionEvent event) {
        String nome = Nome.getText();
        String email = Email.getText();
        String senha = Senha.getText();
        String senhaHotel = SenhaHotel.getText();

        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty() || senhaHotel.isEmpty()) {
            mostrarAlerta("Preencha todos os campos!", Alert.AlertType.WARNING);
            return;
        }

        if (!senhaHotel.equals(SENHA_HOTEL)) {
            mostrarAlerta("Senha do hotel incorreta!", Alert.AlertType.ERROR);
            return;
        }

        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(nome);
        novoUsuario.setEmail(email);
        novoUsuario.setSenha(senha);

        if (usuarioDAO.cadastrarUsuario(novoUsuario)) {
            mostrarAlerta("Usuário cadastrado com sucesso!", Alert.AlertType.INFORMATION);

            Stage telaCadastro = (Stage) Nome.getScene().getWindow();
            telaCadastro.close();

        } else {
            mostrarAlerta("Erro ao cadastrar usuário!", Alert.AlertType.ERROR);
        }
    }

    private void mostrarAlerta(String mensagem, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}