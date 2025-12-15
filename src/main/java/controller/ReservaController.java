package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.event.ActionEvent;
import javafx.stage.Stage;
import model.Reserva;
import model.dao.ConsumoDAO;
import model.dao.ReservaDAO;
import javafx.scene.control.Alert;
import javafx.stage.Modality;
import java.text.DecimalFormat;

import java.io.IOException;
import java.time.LocalDate;

public class ReservaController {

    @FXML private DatePicker dpData;

    @FXML private HBox ap1;
    @FXML private Label responsavel1;
    @FXML private Label telefone1;
    @FXML private Label quantHospedes1;
    @FXML private Label precoHospede1;
    @FXML private Label totalConsumo1;
    @FXML private Label totalGeral1;
    @FXML private Label observacoes1;
    @FXML private Button btnCadastrar1;
    @FXML private Button btnEditar1;
    @FXML private Button btnConsumo1;

    @FXML private HBox ap2;
    @FXML private Label responsavel2;
    @FXML private Label telefone2;
    @FXML private Label quantHospedes2;
    @FXML private Label precoHospede2;
    @FXML private Label totalConsumo2;
    @FXML private Label totalGeral2;
    @FXML private Label observacoes2;
    @FXML private Button btnCadastrar2;
    @FXML private Button btnEditar2;
    @FXML private Button btnConsumo2;

    @FXML private HBox ap3;
    @FXML private Label responsavel3;
    @FXML private Label telefone3;
    @FXML private Label quantHospedes3;
    @FXML private Label precoHospede3;
    @FXML private Label totalConsumo3;
    @FXML private Label totalGeral3;
    @FXML private Label observacoes3;
    @FXML private Button btnCadastrar3;
    @FXML private Button btnEditar3;
    @FXML private Button btnConsumo3;

    @FXML private HBox ap4;
    @FXML private Label responsavel4;
    @FXML private Label telefone4;
    @FXML private Label quantHospedes4;
    @FXML private Label precoHospede4;
    @FXML private Label totalConsumo4;
    @FXML private Label totalGeral4;
    @FXML private Label observacoes4;
    @FXML private Button btnCadastrar4;
    @FXML private Button btnEditar4;
    @FXML private Button btnConsumo4;

    @FXML private HBox ap5;
    @FXML private Label responsavel5;
    @FXML private Label telefone5;
    @FXML private Label quantHospedes5;
    @FXML private Label precoHospede5;
    @FXML private Label totalConsumo5;
    @FXML private Label totalGeral5;
    @FXML private Label observacoes5;
    @FXML private Button btnCadastrar5;
    @FXML private Button btnEditar5;
    @FXML private Button btnConsumo5;

    @FXML private HBox ap6;
    @FXML private Label responsavel6;
    @FXML private Label telefone6;
    @FXML private Label quantHospedes6;
    @FXML private Label precoHospede6;
    @FXML private Label totalConsumo6;
    @FXML private Label totalGeral6;
    @FXML private Label observacoes6;
    @FXML private Button btnCadastrar6;
    @FXML private Button btnEditar6;
    @FXML private Button btnConsumo6;

    @FXML private HBox ap7;
    @FXML private Label responsavel7;
    @FXML private Label telefone7;
    @FXML private Label quantHospedes7;
    @FXML private Label precoHospede7;
    @FXML private Label totalConsumo7;
    @FXML private Label totalGeral7;
    @FXML private Label observacoes7;
    @FXML private Button btnCadastrar7;
    @FXML private Button btnEditar7;
    @FXML private Button btnConsumo7;

    @FXML private HBox ap8;
    @FXML private Label responsavel8;
    @FXML private Label telefone8;
    @FXML private Label quantHospedes8;
    @FXML private Label precoHospede8;
    @FXML private Label totalConsumo8;
    @FXML private Label totalGeral8;
    @FXML private Label observacoes8;
    @FXML private Button btnCadastrar8;
    @FXML private Button btnEditar8;
    @FXML private Button btnConsumo8;

    @FXML private HBox ap9;
    @FXML private Label responsavel9;
    @FXML private Label telefone9;
    @FXML private Label quantHospedes9;
    @FXML private Label precoHospede9;
    @FXML private Label totalConsumo9;
    @FXML private Label totalGeral9;
    @FXML private Label observacoes9;
    @FXML private Button btnCadastrar9;
    @FXML private Button btnEditar9;
    @FXML private Button btnConsumo9;

    @FXML private HBox ap10;
    @FXML private Label responsavel10;
    @FXML private Label telefone10;
    @FXML private Label quantHospedes10;
    @FXML private Label precoHospede10;
    @FXML private Label totalConsumo10;
    @FXML private Label totalGeral10;
    @FXML private Label observacoes10;
    @FXML private Button btnCadastrar10;
    @FXML private Button btnEditar10;
    @FXML private Button btnConsumo10;

    @FXML private HBox ap11;
    @FXML private Label responsavel11;
    @FXML private Label telefone11;
    @FXML private Label quantHospedes11;
    @FXML private Label precoHospede11;
    @FXML private Label totalConsumo11;
    @FXML private Label totalGeral11;
    @FXML private Label observacoes11;
    @FXML private Button btnCadastrar11;
    @FXML private Button btnEditar11;
    @FXML private Button btnConsumo11;

    @FXML private HBox ap12;
    @FXML private Label responsavel12;
    @FXML private Label telefone12;
    @FXML private Label quantHospedes12;
    @FXML private Label precoHospede12;
    @FXML private Label totalConsumo12;
    @FXML private Label totalGeral12;
    @FXML private Label observacoes12;
    @FXML private Button btnCadastrar12;
    @FXML private Button btnEditar12;
    @FXML private Button btnConsumo12;

    @FXML
    public void initialize() {
        dpData.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                atualizarTodosApartamentos();
            }
        });

        dpData.setValue(LocalDate.now());

        atualizarTodosApartamentos();

        calcularTodosTotaisGerais();

        carregarTodosTotaisConsumo();
    }

    private void atualizarTodosApartamentos() {
        for (int i = 1; i <= 12; i++) {
            atualizarApartamento(i);
        }
    }

    private void atualizarApartamento(int numero) {
        LocalDate dataSelecionada = dpData.getValue();
        if (dataSelecionada == null) return;

        Reserva reserva = ReservaDAO.buscarReservaPorApartamentoEData(numero, dataSelecionada);

        if (reserva != null) {
            try {

                double totalConsumoPeriodo = ConsumoDAO.calcularTotalConsumoReserva(
                        numero,
                        reserva.getDataEntrada(),
                        reserva.getDataSaida()
                );


                if (Math.abs(reserva.getTotalConsumo() - totalConsumoPeriodo) > 0.01) {
                    ReservaDAO.atualizarTotalConsumo(reserva.getId(), totalConsumoPeriodo);

                    reserva = ReservaDAO.buscarPorId(reserva.getId());
                }
            } catch (Exception e) {
                System.out.println("Erro ao atualizar consumo AP " + numero + ": " + e.getMessage());
            }
        }

        switch (numero) {
            case 1:
                atualizarUICompleto(ap1, responsavel1, telefone1, quantHospedes1, precoHospede1,
                        totalConsumo1, totalGeral1, observacoes1, btnCadastrar1, btnEditar1, reserva, 1);
                break;
            case 2:
                atualizarUICompleto(ap2, responsavel2, telefone2, quantHospedes2, precoHospede2,
                        totalConsumo2, totalGeral2, observacoes2, btnCadastrar2, btnEditar2, reserva, 2);
                break;
            case 3:
                atualizarUICompleto(ap3, responsavel3, telefone3, quantHospedes3, precoHospede3,
                        totalConsumo3, totalGeral3, observacoes3, btnCadastrar3, btnEditar3, reserva, 3);
                break;
            case 4:
                atualizarUICompleto(ap4, responsavel4, telefone4, quantHospedes4, precoHospede4,
                        totalConsumo4, totalGeral4, observacoes4, btnCadastrar4, btnEditar4, reserva, 4);
                break;
            case 5:
                atualizarUICompleto(ap5, responsavel5, telefone5, quantHospedes5, precoHospede5,
                        totalConsumo5, totalGeral5, observacoes5, btnCadastrar5, btnEditar5, reserva, 5);
                break;
            case 6:
                atualizarUICompleto(ap6, responsavel6, telefone6, quantHospedes6, precoHospede6,
                        totalConsumo6, totalGeral6, observacoes6, btnCadastrar6, btnEditar6, reserva, 6);
                break;
            case 7:
                atualizarUICompleto(ap7, responsavel7, telefone7, quantHospedes7, precoHospede7,
                        totalConsumo7, totalGeral7, observacoes7, btnCadastrar7, btnEditar7, reserva, 7);
                break;
            case 8:
                atualizarUICompleto(ap8, responsavel8, telefone8, quantHospedes8, precoHospede8,
                        totalConsumo8, totalGeral8, observacoes8, btnCadastrar8, btnEditar8, reserva, 8);
                break;
            case 9:
                atualizarUICompleto(ap9, responsavel9, telefone9, quantHospedes9, precoHospede9,
                        totalConsumo9, totalGeral9, observacoes9, btnCadastrar9, btnEditar9, reserva, 9);
                break;
            case 10:
                atualizarUICompleto(ap10, responsavel10, telefone10, quantHospedes10, precoHospede10,
                        totalConsumo10, totalGeral10, observacoes10, btnCadastrar10, btnEditar10, reserva, 10);
                break;
            case 11:
                atualizarUICompleto(ap11, responsavel11, telefone11, quantHospedes11, precoHospede11,
                        totalConsumo11, totalGeral11, observacoes11, btnCadastrar11, btnEditar11, reserva, 11);
                break;
            case 12:
                atualizarUICompleto(ap12, responsavel12, telefone12, quantHospedes12, precoHospede12,
                        totalConsumo12, totalGeral12, observacoes12, btnCadastrar12, btnEditar12, reserva, 12);
                break;
        }
    }

    private void atualizarUICompleto(HBox ap, Label responsavel, Label telefone,
                                     Label quantHospedes, Label precoHospede,
                                     Label totalConsumo, Label totalGeral, Label observacoes,
                                     Button btnCadastrar, Button btnEditar, Reserva reserva,
                                     int numeroApartamento) {

        if (ap == null) return;

        LocalDate dataSelecionada = dpData.getValue();

        if (reserva == null) {

            ap.setStyle("-fx-background-color: white; -fx-border-color: #34A853; -fx-border-width: 3; -fx-border-radius: 10;");
            if (responsavel != null) responsavel.setText("LIVRE");
            if (telefone != null) telefone.setText("");
            if (quantHospedes != null) quantHospedes.setText("0");
            if (precoHospede != null) precoHospede.setText("0.00");
            if (observacoes != null) observacoes.setText("");

            try {
                double consumoDia = 0.0;
                if (dataSelecionada != null) {
                    consumoDia = ConsumoDAO.buscarTotalPorApartamentoEData(numeroApartamento, dataSelecionada);
                }
                if (totalConsumo != null) totalConsumo.setText(String.format("R$ %.2f", consumoDia));
            } catch (Exception e) {
                if (totalConsumo != null) totalConsumo.setText("R$ 0,00");
            }

            if (totalGeral != null) {
                try {
                    double consumoDia = 0.0;
                    if (dataSelecionada != null) {
                        consumoDia = ConsumoDAO.buscarTotalPorApartamentoEData(numeroApartamento, dataSelecionada);
                    }
                    totalGeral.setText(String.format("R$ %.2f", consumoDia));
                } catch (Exception e) {
                    totalGeral.setText("R$ 0,00");
                }
            }

            if (btnCadastrar != null) btnCadastrar.setVisible(true);
            if (btnEditar != null) btnEditar.setVisible(false);

        } else {
            ap.setStyle("-fx-background-color: white; -fx-border-color: #EA4335; -fx-border-width: 3; -fx-border-radius: 10;");
            if (responsavel != null) responsavel.setText(reserva.getResponsavel());
            if (telefone != null) telefone.setText(reserva.getTelefone());
            if (quantHospedes != null) quantHospedes.setText(String.valueOf(reserva.getQuantHospedes()));
            if (precoHospede != null) precoHospede.setText(String.format("%.2f", reserva.getPrecoPorHospede()));
            if (observacoes != null) observacoes.setText(reserva.getObservacoes());

            if (totalConsumo != null) {
                totalConsumo.setText(String.format("R$ %.2f", reserva.getTotalConsumo()));
            }

            if (totalGeral != null) {
                totalGeral.setText(String.format("R$ %.2f", reserva.getTotalGeral()));
            }

            if (btnCadastrar != null) btnCadastrar.setVisible(false);
            if (btnEditar != null) btnEditar.setVisible(true);
        }
    }

    @FXML
    private void abrirCadastroReserva(ActionEvent event) {
        Button botaoClicado = (Button) event.getSource();
        String id = botaoClicado.getId();

        int numeroApartamento = Integer.parseInt(id.replace("btnCadastrar", ""));

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/CadastroReserva.fxml"));
            Parent root = loader.load();

            CadastroReservaController controller = loader.getController();
            controller.setApartamento(numeroApartamento);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Cadastrar Reserva - AP " + numeroApartamento);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            atualizarTodosApartamentos();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void abrirEditarReserva(ActionEvent event) {

        try {
            Button botaoClicado = (Button) event.getSource();
            String id = botaoClicado.getId();

            int numeroApartamento = Integer.parseInt(id.replace("btnEditar", ""));

            LocalDate dataSelecionada = dpData.getValue();

            if (dataSelecionada == null) {
                mostrarAlerta("Selecione uma data primeiro!", Alert.AlertType.WARNING);
                return;
            }

            Reserva reserva = ReservaDAO.buscarReservaPorApartamentoEData(numeroApartamento, dataSelecionada);

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/CadastroReserva.fxml"));
            Parent root = loader.load();

            CadastroReservaController controller = loader.getController();

            controller.setApartamento(numeroApartamento);

            controller.carregarDadosReserva(reserva);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Editar Reserva - AP " + numeroApartamento);

            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            atualizarTodosApartamentos();


        } catch (NumberFormatException e) {
            System.out.println(" ERRO NumberFormat: " + e.getMessage());
            e.printStackTrace();
            mostrarAlerta("Erro ao identificar o apartamento!", Alert.AlertType.ERROR);
        } catch (NullPointerException e) {
            System.out.println(" ERRO NullPointer: " + e.getMessage());
            e.printStackTrace();
            mostrarAlerta("Erro: Componente não encontrado!", Alert.AlertType.ERROR);
        } catch (Exception e) {
            System.out.println(" ERRO Geral: " + e.getMessage());
            e.printStackTrace();
            mostrarAlerta("Erro ao abrir edição: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void carregarTodosTotaisConsumo() {
        for (int apto = 1; apto <= 12; apto++) {
            atualizarTotalConsumo(apto);
        }
    }

    @FXML
    private void abrirCadastroConsumo(ActionEvent event) {

        Button btnClicado = (Button) event.getSource();
        int numeroApartamento = 0;

        if (btnClicado == btnConsumo1) {
            numeroApartamento = 1;
        }
        else if (btnClicado == btnConsumo2) {
            numeroApartamento = 2;
        }
        else if (btnClicado == btnConsumo3) {
            numeroApartamento = 3;
        }
        else if (btnClicado == btnConsumo4) {
            numeroApartamento = 4;
        }
        else if (btnClicado == btnConsumo5) {
            numeroApartamento = 5;
        }
        else if (btnClicado == btnConsumo6) {
            numeroApartamento = 6;
        }
        else if (btnClicado == btnConsumo7) {
            numeroApartamento = 7;
        }
        else if (btnClicado == btnConsumo8) {
            numeroApartamento = 8;
        }
        else if (btnClicado == btnConsumo9) {
            numeroApartamento = 9;
        }
        else if (btnClicado == btnConsumo10) {
            numeroApartamento = 10;
        }
        else if (btnClicado == btnConsumo11) {
            numeroApartamento = 11;
        }
        else if (btnClicado == btnConsumo12) {
            numeroApartamento = 12;
        }

        if (numeroApartamento > 0) {
            abrirTelaConsumo(numeroApartamento);
        } else {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setContentText("Não foi possível identificar o apartamento.");
            alert.showAndWait();
        }
    }

    private void atualizarTotalConsumo(int apartamento) {
        try {
            LocalDate dataSelecionada = dpData.getValue();
            double total = 0.0;

            if (dataSelecionada != null) {
                total = ConsumoDAO.buscarTotalPorApartamentoEData(apartamento, dataSelecionada);
            }

            switch (apartamento) {
                case 1:
                    if (totalConsumo1 != null) totalConsumo1.setText(String.format("R$%.2f", total));
                    break;
                case 2:
                    if (totalConsumo2 != null) totalConsumo2.setText(String.format("R$%.2f", total));
                    break;
                case 3:
                    if (totalConsumo3 != null) totalConsumo3.setText(String.format("R$%.2f", total));
                    break;
                case 4:
                    if (totalConsumo4 != null) totalConsumo4.setText(String.format("R$%.2f", total));
                    break;
                case 5:
                    if (totalConsumo5 != null) totalConsumo5.setText(String.format("R$%.2f", total));
                    break;
                case 6:
                    if (totalConsumo6 != null) totalConsumo6.setText(String.format("R$%.2f", total));
                    break;
                case 7:
                    if (totalConsumo7 != null) totalConsumo7.setText(String.format("R$%.2f", total));
                    break;
                case 8:
                    if (totalConsumo8 != null) totalConsumo8.setText(String.format("R$%.2f", total));
                    break;
                case 9:
                    if (totalConsumo9 != null) totalConsumo9.setText(String.format("R$%.2f", total));
                    break;
                case 10:
                    if (totalConsumo10 != null) totalConsumo10.setText(String.format("R$%.2f", total));
                    break;
                case 11:
                    if (totalConsumo11 != null) totalConsumo11.setText(String.format("R$%.2f", total));
                    break;
                case 12:
                    if (totalConsumo12 != null) totalConsumo12.setText(String.format("R$%.2f", total));
                    break;
            }

            calcularEAtualizarTotalGeral(apartamento);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void abrirTelaConsumo(int numeroApartamento) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/consumo.fxml"));
            Parent root = loader.load();

            ConsumoController controller = loader.getController();

            LocalDate dataSelecionada = dpData.getValue();
            if (dataSelecionada == null) {
                dataSelecionada = LocalDate.now();
            }

            controller.setDados(numeroApartamento, dataSelecionada);

            Stage stage = new Stage();
            stage.setTitle(" AP " + numeroApartamento);
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            atualizarTotalConsumo(numeroApartamento);
            atualizarApartamento(numeroApartamento);

        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setContentText("Erro ao abrir tela de consumo: " + e.getMessage());
            alert.showAndWait();
        }
    }

    private void calcularEAtualizarTotalGeral(int apto) {
        try {

            String quantText = "";
            String precoText = "";
            String consumoText = "";

            switch(apto) {
                case 1:
                    quantText = quantHospedes1 != null ? quantHospedes1.getText() : "";
                    precoText = precoHospede1 != null ? precoHospede1.getText() : "";
                    consumoText = totalConsumo1 != null ? totalConsumo1.getText() : "";
                    break;
                case 2:
                    quantText = quantHospedes2 != null ? quantHospedes2.getText() : "";
                    precoText = precoHospede2 != null ? precoHospede2.getText() : "";
                    consumoText = totalConsumo2 != null ? totalConsumo2.getText() : "";
                    break;
                case 3:
                    quantText = quantHospedes3 != null ? quantHospedes3.getText() : "";
                    precoText = precoHospede3 != null ? precoHospede3.getText() : "";
                    consumoText = totalConsumo3 != null ? totalConsumo3.getText() : "";
                    break;
                case 4:
                    quantText = quantHospedes4 != null ? quantHospedes4.getText() : "";
                    precoText = precoHospede4 != null ? precoHospede4.getText() : "";
                    consumoText = totalConsumo4 != null ? totalConsumo4.getText() : "";
                    break;
                case 5:
                    quantText = quantHospedes5 != null ? quantHospedes5.getText() : "";
                    precoText = precoHospede5 != null ? precoHospede5.getText() : "";
                    consumoText = totalConsumo5 != null ? totalConsumo5.getText() : "";
                    break;
                case 6:
                    quantText = quantHospedes6 != null ? quantHospedes6.getText() : "";
                    precoText = precoHospede6 != null ? precoHospede6.getText() : "";
                    consumoText = totalConsumo6 != null ? totalConsumo6.getText() : "";
                    break;
                case 7:
                    quantText = quantHospedes7 != null ? quantHospedes7.getText() : "";
                    precoText = precoHospede7 != null ? precoHospede7.getText() : "";
                    consumoText = totalConsumo7 != null ? totalConsumo7.getText() : "";
                    break;
                case 8:
                    quantText = quantHospedes8 != null ? quantHospedes8.getText() : "";
                    precoText = precoHospede8 != null ? precoHospede8.getText() : "";
                    consumoText = totalConsumo8 != null ? totalConsumo8.getText() : "";
                    break;
                case 9:
                    quantText = quantHospedes9 != null ? quantHospedes9.getText() : "";
                    precoText = precoHospede9 != null ? precoHospede9.getText() : "";
                    consumoText = totalConsumo9 != null ? totalConsumo9.getText() : "";
                    break;
                case 10:
                    quantText = quantHospedes10 != null ? quantHospedes10.getText() : "";
                    precoText = precoHospede10 != null ? precoHospede10.getText() : "";
                    consumoText = totalConsumo10 != null ? totalConsumo10.getText() : "";
                    break;
                case 11:
                    quantText = quantHospedes11 != null ? quantHospedes11.getText() : "";
                    precoText = precoHospede11 != null ? precoHospede11.getText() : "";
                    consumoText = totalConsumo11 != null ? totalConsumo11.getText() : "";
                    break;
                case 12:
                    quantText = quantHospedes12 != null ? quantHospedes12.getText() : "";
                    precoText = precoHospede12 != null ? precoHospede12.getText() : "";
                    consumoText = totalConsumo12 != null ? totalConsumo12.getText() : "";
                    break;
            }

            int quant = 0;
            if (quantText != null && !quantText.trim().isEmpty() && !quantText.equals("null") && !quantText.equals("LIVRE")) {
                try {
                    quant = Integer.parseInt(quantText.trim());
                } catch (NumberFormatException e) {
                    System.out.println("Erro no tratamento da quantidade de hospedes!");
                }
            }

            double preco = 0.0;
            if (precoText != null && !precoText.trim().isEmpty() && !precoText.equals("null")) {
                try {
                    String limpo = precoText.replaceAll("[^0-9.,]", "").replace(",", ".");
                    preco = Double.parseDouble(limpo);
                } catch (NumberFormatException e) {
                    System.out.println("Erro no tratamento do valor por hospede do apartamento!");
                }
            }

            double consumo = 0.0;
            if (consumoText != null && !consumoText.trim().isEmpty() && !consumoText.equals("null")) {
                try {
                    String limpo = consumoText.replace("R$", "").replace(",", ".").trim();
                    consumo = Double.parseDouble(limpo);
                } catch (Exception e) {
                    System.out.println("Erro no tratamento do valor total do consumo!");
                }
            }

            double totalGeral = (quant * preco) + consumo;

            DecimalFormat df = new DecimalFormat("R$ #,##0.00");
            String totalFormatado = df.format(totalGeral);

            switch(apto) {
                case 1:
                    if (totalGeral1 != null) totalGeral1.setText(totalFormatado);
                    break;
                case 2:
                    if (totalGeral2 != null) totalGeral2.setText(totalFormatado);
                    break;
                case 3:
                    if (totalGeral3 != null) totalGeral3.setText(totalFormatado);
                    break;
                case 4:
                    if (totalGeral4 != null) totalGeral4.setText(totalFormatado);
                    break;
                case 5:
                    if (totalGeral5 != null) totalGeral5.setText(totalFormatado);
                    break;
                case 6:
                    if (totalGeral6 != null) totalGeral6.setText(totalFormatado);
                    break;
                case 7:
                    if (totalGeral7 != null) totalGeral7.setText(totalFormatado);
                    break;
                case 8:
                    if (totalGeral8 != null) totalGeral8.setText(totalFormatado);
                    break;
                case 9:
                    if (totalGeral9 != null) totalGeral9.setText(totalFormatado);
                    break;
                case 10:
                    if (totalGeral10 != null) totalGeral10.setText(totalFormatado);
                    break;
                case 11:
                    if (totalGeral11 != null) totalGeral11.setText(totalFormatado);
                    break;
                case 12:
                    if (totalGeral12 != null) totalGeral12.setText(totalFormatado);
                    break;
            }

        } catch (Exception e) {
            System.out.println("Erro ao calcular e setar o Total Formatado do Apartamento!");
        }
    }

    private void calcularTodosTotaisGerais() {
        for (int apto = 1; apto <= 12; apto++) {
            calcularEAtualizarTotalGeral(apto);
        }
    }

    private void mostrarAlerta(String mensagem, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

}
