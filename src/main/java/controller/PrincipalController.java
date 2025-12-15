package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import java.io.IOException;

public class PrincipalController{

    @FXML
    private BorderPane borderPanePrincipal;

    private void carregarTelaCentro(String caminhoFXML) {
        try {
            AnchorPane novaTela = FXMLLoader.load(getClass().getResource(caminhoFXML));
            borderPanePrincipal.setCenter(novaTela);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void abrirCadastroHospede() {
        carregarTelaCentro("/view/cadastroHospede.fxml");
    }

    @FXML
    private void abrirReservas() {
        carregarTelaCentro("/view/reservas.fxml");
    }

    @FXML
    private void abrirFinanceiro() {
        carregarTelaCentro("/view/financeiro.fxml");
    }

}