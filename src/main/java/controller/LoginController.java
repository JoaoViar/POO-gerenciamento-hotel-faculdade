package controller;

import model.dao.UsuarioDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;

public class LoginController {

    @FXML
    private TextField Email;
    @FXML
    private PasswordField Senha;

    // Instancia para comunicação
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    void entrarPrincipal(ActionEvent event) {
        String email = Email.getText();
        String senha = Senha.getText();

        if (usuarioDAO.verificarLogin(email, senha)) {

            try {
                // Nova tela
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/principal.fxml"));
                Parent root = loader.load();
                //Nova janela
                Stage stage = new Stage();
                stage.setTitle("Tela Principal");
                stage.setScene(new Scene(root));
                stage.setMaximized(true);
                stage.show();

                //Fechar a tela d elogin
                Stage telaLogin = (Stage) Email.getScene().getWindow();
                telaLogin.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            mostrarAlerta("Email ou senha incorretos!", Alert.AlertType.ERROR);
        }
    }

    @FXML
    void abrirCadastro(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/cadastro.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Cadastro de Usuário");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void mostrarAlerta(String mensagem, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}