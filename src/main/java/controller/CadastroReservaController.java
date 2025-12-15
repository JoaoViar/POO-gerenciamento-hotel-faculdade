package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Reserva;
import model.dao.ConsumoDAO;
import model.dao.ReservaDAO;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

public class CadastroReservaController {

    @FXML private Label lblApartamento;
    @FXML private TextField txtResponsavel;
    @FXML private TextField txtTelefone;
    @FXML private TextField txtHospedes;
    @FXML private TextField txtPreco;
    @FXML private DatePicker dpEntrada;
    @FXML private DatePicker dpSaida;
    @FXML private TextArea txtObservacoes;

    private int apartamento;
    private Reserva reservaExistente;

    public void setApartamento(int numero) {
        this.apartamento = numero;
        lblApartamento.setText("AP: " + numero);
        dpEntrada.setValue(LocalDate.now());
        dpSaida.setValue(LocalDate.now().plusDays(1));
    }

    public void carregarDadosReserva(Reserva reserva) {
        this.reservaExistente = reserva;
        txtResponsavel.setText(reserva.getResponsavel());
        txtTelefone.setText(reserva.getTelefone());
        txtHospedes.setText(String.valueOf(reserva.getQuantHospedes()));
        txtPreco.setText(String.valueOf(reserva.getPrecoPorHospede()));
        dpEntrada.setValue(reserva.getDataEntrada());
        dpSaida.setValue(reserva.getDataSaida());
        txtObservacoes.setText(reserva.getObservacoes());
    }

    @FXML
    private void salvar() {
        if (txtResponsavel.getText().isEmpty() || txtHospedes.getText().isEmpty() ||
                txtPreco.getText().isEmpty() || dpEntrada.getValue() == null || dpSaida.getValue() == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Atenção");
            alert.setHeaderText(null);
            alert.setContentText("Preencha todos os campos obrigatórios!");
            alert.showAndWait();
            return;
        }

        try {
            Reserva reserva;

            if (reservaExistente != null) {
                reserva = reservaExistente;
            } else {
                reserva = new Reserva();
                reserva.setApartamento(apartamento);
            }

            reserva.setResponsavel(txtResponsavel.getText());
            reserva.setTelefone(txtTelefone.getText());
            reserva.setQuantHospedes(Integer.parseInt(txtHospedes.getText()));
            reserva.setPrecoPorHospede(Double.parseDouble(txtPreco.getText()));
            reserva.setDataEntrada(dpEntrada.getValue());
            reserva.setDataSaida(dpSaida.getValue());
            reserva.setObservacoes(txtObservacoes.getText());
            reserva.setTotalBase(reserva.getQuantHospedes() * reserva.getPrecoPorHospede());

            LocalDate entrada = reserva.getDataEntrada();
            LocalDate saida = reserva.getDataSaida();
            long numeroDias = ChronoUnit.DAYS.between(entrada, saida);

            double totalConsumo = ConsumoDAO.calcularTotalConsumoReserva(
                    apartamento,
                    reserva.getDataEntrada(),
                    reserva.getDataSaida()
            );
            reserva.setTotalConsumo(totalConsumo);
            reserva.setTotalGeral(reserva.getTotalBase() * numeroDias + totalConsumo);

            boolean salvou;
            if (reservaExistente != null) {
                salvou = ReservaDAO.atualizar(reserva);
            } else {
                salvou = ReservaDAO.inserir(reserva);
            }

            if (salvou) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Sucesso");
                alert.setHeaderText(null);
                alert.setContentText(reservaExistente != null ? "Reserva atualizada com sucesso!" : "Reserva cadastrada com sucesso!");
                alert.showAndWait();

                Stage stage = (Stage) txtResponsavel.getScene().getWindow();
                stage.close();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erro");
                alert.setHeaderText(null);
                alert.setContentText("Erro ao salvar reserva!");
                alert.showAndWait();
            }

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setHeaderText(null);
            alert.setContentText("Verifique os dados informados!");
            alert.showAndWait();
        }
    }

    @FXML
    private void cancelar() {
        Stage stage = (Stage) txtResponsavel.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void excluirReserva() {
        if (reservaExistente == null) {
            mostrarAlerta("Nenhuma reserva para excluir!", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Confirmar Exclusão");
        confirmacao.setHeaderText("Excluir Reserva");
        confirmacao.setContentText("Tem certeza que deseja excluir a reserva do AP " + apartamento + "?");

        Optional<ButtonType> resultado = confirmacao.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            boolean excluiu = ReservaDAO.excluir(reservaExistente.getId());

            if (excluiu) {
                Stage stage = (Stage) txtResponsavel.getScene().getWindow();
                stage.close();
            } else {
                mostrarAlerta("Erro ao excluir reserva!", Alert.AlertType.ERROR);
            }
        }
    }

    private void mostrarAlerta(String mensagem, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}