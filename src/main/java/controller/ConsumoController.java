package controller;

import model.Consumo;
import model.Reserva;
import model.dao.ConsumoDAO;
import model.dao.ReservaDAO;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class ConsumoController implements Initializable {

    @FXML private Label lblApartamento;
    @FXML private Spinner<Integer> spRefrigerante;
    @FXML private Spinner<Integer> spAguaComGas;
    @FXML private Spinner<Integer> spAguaSemGas;
    @FXML private Spinner<Integer> spCerveja;
    @FXML private Spinner<Integer> spWaffer;
    @FXML private Spinner<Integer> spBolacha;
    @FXML private Spinner<Integer> spSalgadinho;
    @FXML private Label lblTotal;
    @FXML private Button btnSalvar;
    @FXML private Button btnSair;

    private int apartamento;
    private LocalDate dataConsumo;
    private Consumo consumoAtual;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configurarSpinners();
        configurarEventos();
    }

    public void setDados(int apartamento, LocalDate dataConsumo) {
        this.apartamento = apartamento;
        this.dataConsumo = dataConsumo;
        lblApartamento.setText("AP " + apartamento);
        carregarConsumo();
    }

    private void configurarSpinners() {
        spRefrigerante.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0));
        spAguaComGas.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0));
        spAguaSemGas.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0));
        spCerveja.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0));
        spWaffer.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0));
        spBolacha.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0));
        spSalgadinho.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0));
    }

    private void configurarEventos() {
        spRefrigerante.valueProperty().addListener((obs, oldVal, newVal) -> calcularTotal());
        spAguaComGas.valueProperty().addListener((obs, oldVal, newVal) -> calcularTotal());
        spAguaSemGas.valueProperty().addListener((obs, oldVal, newVal) -> calcularTotal());
        spCerveja.valueProperty().addListener((obs, oldVal, newVal) -> calcularTotal());
        spWaffer.valueProperty().addListener((obs, oldVal, newVal) -> calcularTotal());
        spBolacha.valueProperty().addListener((obs, oldVal, newVal) -> calcularTotal());
        spSalgadinho.valueProperty().addListener((obs, oldVal, newVal) -> calcularTotal());

        btnSalvar.setOnAction(e -> salvarConsumo());
        btnSair.setOnAction(e -> fecharJanela());
    }

    private void carregarConsumo() {
        consumoAtual = ConsumoDAO.buscarPorApartamentoEData(apartamento, dataConsumo);

        if (consumoAtual != null) {
            spRefrigerante.getValueFactory().setValue(consumoAtual.getRefrigerante());
            spAguaComGas.getValueFactory().setValue(consumoAtual.getAguaComGas());
            spAguaSemGas.getValueFactory().setValue(consumoAtual.getAguaSemGas());
            spCerveja.getValueFactory().setValue(consumoAtual.getCerveja());
            spWaffer.getValueFactory().setValue(consumoAtual.getWaffer());
            spBolacha.getValueFactory().setValue(consumoAtual.getBolacha());
            spSalgadinho.getValueFactory().setValue(consumoAtual.getSalgadinho());
            calcularTotal();
        }
    }

    private void calcularTotal() {
        Consumo temp = new Consumo();
        temp.setRefrigerante(spRefrigerante.getValue());
        temp.setAguaComGas(spAguaComGas.getValue());
        temp.setAguaSemGas(spAguaSemGas.getValue());
        temp.setCerveja(spCerveja.getValue());
        temp.setWaffer(spWaffer.getValue());
        temp.setBolacha(spBolacha.getValue());
        temp.setSalgadinho(spSalgadinho.getValue());
        temp.calcularTotal();

        lblTotal.setText(String.format("R$ %.2f", temp.getTotal()));
    }

    @FXML
    private void salvarConsumo() {
        if (consumoAtual == null) {
            consumoAtual = new Consumo(apartamento);
            consumoAtual.setDataConsumo(dataConsumo);
        }

        consumoAtual.setRefrigerante(spRefrigerante.getValue());
        consumoAtual.setAguaComGas(spAguaComGas.getValue());
        consumoAtual.setAguaSemGas(spAguaSemGas.getValue());
        consumoAtual.setCerveja(spCerveja.getValue());
        consumoAtual.setWaffer(spWaffer.getValue());
        consumoAtual.setBolacha(spBolacha.getValue());
        consumoAtual.setSalgadinho(spSalgadinho.getValue());
        consumoAtual.calcularTotal();

        if (ConsumoDAO.salvar(consumoAtual)) {
            atualizarReservaComConsumo();

        } else {
            mostrarAlerta("Erro", "Não foi possível salvar o consumo.", Alert.AlertType.ERROR);
        }
    }

    private void atualizarReservaComConsumo() {
        try {
            Reserva reserva = ReservaDAO.buscarReservaPorApartamentoEData(apartamento, dataConsumo);

            if (reserva != null) {
                double totalConsumoPeriodo = ConsumoDAO.calcularTotalConsumoReserva(
                        apartamento,
                        reserva.getDataEntrada(),
                        reserva.getDataSaida()
                );

                ReservaDAO.atualizarTotalConsumo(reserva.getId(), totalConsumoPeriodo);
            }
        } catch (Exception e) {
            System.out.println("Erro ao atualizar reserva com consumo: " + e.getMessage());
        }
    }

    @FXML
    private void fecharJanela() {
        Stage stage = (Stage) btnSair.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(String titulo, String mensagem, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}