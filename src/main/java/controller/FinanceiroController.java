package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import model.Despesa;
import model.dao.ConsumoDAO;
import model.dao.DespesaDAO;
import model.dao.ReservaDAO;

import java.net.URL;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class FinanceiroController implements Initializable {

    @FXML private DatePicker dpDataInicio;
    @FXML private DatePicker dpDataFim;
    @FXML private Button btnFiltrar;

    @FXML private DatePicker dpDataDespesa;
    @FXML private TextField txtDescricao;
    @FXML private TextField txtValor;
    @FXML private ComboBox<String> cbCategoria;
    @FXML private Button btnAdicionar;
    @FXML private Button btnEditar;
    @FXML private Button btnCancelar;

    @FXML private TableView<Despesa> tabelaDespesas;
    @FXML private TableColumn<Despesa, String> colData;
    @FXML private TableColumn<Despesa, String> colDescricao;
    @FXML private TableColumn<Despesa, String> colValor;
    @FXML private TableColumn<Despesa, String> colCategoria;
    @FXML private TableColumn<Despesa, Void> colAcoes;

    @FXML private Label lblTotalDespesas;
    @FXML private Label lblFaturamento;
    @FXML private Label lblLucro;

    private ObservableList<Despesa> listaDespesas;
    private DecimalFormat df = new DecimalFormat("R$ #,##0.00");
    private Despesa despesaEditando;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configurarCategorias();
        configurarTabela();
        configurarDatas();
        configurarEventos();
        carregarDados();
        calcularResumo();
        modoAdicionar();
    }

    private void configurarCategorias() {
        ObservableList<String> categorias = FXCollections.observableArrayList(
                "Alimentação", "Limpeza", "Manutenção", "Energia",
                "Água", "Internet", "Funcionários", "Marketing", "Outros"
        );
        cbCategoria.setItems(categorias);
        cbCategoria.getSelectionModel().selectFirst();
    }

    private void configurarTabela() {
        colData.setCellValueFactory(new PropertyValueFactory<>("data"));
        colDescricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        colValor.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleStringProperty(
                    df.format(cellData.getValue().getValor())
            );
        });
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));

        colAcoes.setCellFactory(param -> new TableCell<Despesa, Void>() {
            private final Button btnEditar = new Button("Editar");
            private final Button btnExcluir = new Button("Excluir");
            private final HBox botoes = new HBox(5, btnEditar, btnExcluir);

            {
                btnEditar.setOnAction(event -> {
                    Despesa despesa = getTableView().getItems().get(getIndex());
                    editarDespesa(despesa);
                });
                btnEditar.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold;");

                btnExcluir.setOnAction(event -> {
                    Despesa despesa = getTableView().getItems().get(getIndex());
                    excluirDespesa(despesa);
                });
                btnExcluir.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");
                botoes.setStyle("-fx-alignment: center;");
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(botoes);
                }
            }
        });

        listaDespesas = FXCollections.observableArrayList();
        tabelaDespesas.setItems(listaDespesas);

        tabelaDespesas.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {
                    if (newSelection != null) {
                        preencherCampos(newSelection);
                    }
                }
        );
    }

    private void configurarDatas() {
        LocalDate hoje = LocalDate.now();
        dpDataInicio.setValue(hoje.withDayOfMonth(1));
        dpDataFim.setValue(hoje.withDayOfMonth(hoje.lengthOfMonth()));
        dpDataDespesa.setValue(hoje);
    }

    private void configurarEventos() {
        btnFiltrar.setOnAction(e -> {
            carregarDados();
            calcularResumo();
        });

        btnAdicionar.setOnAction(e -> {
            if (despesaEditando != null) {
                atualizarDespesa();
            } else {
                adicionarDespesa();
            }
        });

        btnEditar.setOnAction(e -> {
            Despesa selecionada = tabelaDespesas.getSelectionModel().getSelectedItem();
            if (selecionada != null) {
                editarDespesa(selecionada);
            } else {
                mostrarMensagem("Atenção", "Selecione uma despesa para editar!", Alert.AlertType.WARNING);
            }
        });

        btnCancelar.setOnAction(e -> {
            modoAdicionar();
            limparCampos();
        });

        txtValor.setOnAction(e -> {
            if (despesaEditando != null) {
                atualizarDespesa();
            } else {
                adicionarDespesa();
            }
        });
    }

    private void carregarDados() {
        LocalDate inicio = dpDataInicio.getValue();
        LocalDate fim = dpDataFim.getValue();

        if (inicio != null && fim != null) {
            List<Despesa> despesas = DespesaDAO.listarPorPeriodo(inicio, fim);
            listaDespesas.setAll(despesas);
        }
    }

    private void modoAdicionar() {
        despesaEditando = null;
        btnAdicionar.setText("Adicionar");
        btnEditar.setDisable(false);
        btnCancelar.setVisible(false);
        limparCampos();
    }

    private void modoEdicao() {
        btnAdicionar.setText("Salvar");
        btnEditar.setDisable(true);
        btnCancelar.setVisible(true);
    }

    private void limparCampos() {
        txtDescricao.clear();
        txtValor.clear();
        dpDataDespesa.setValue(LocalDate.now());
        cbCategoria.getSelectionModel().selectFirst();
        tabelaDespesas.getSelectionModel().clearSelection();
    }

    private void preencherCampos(Despesa despesa) {
        txtDescricao.setText(despesa.getDescricao());
        txtValor.setText(String.valueOf(despesa.getValor()));
        dpDataDespesa.setValue(despesa.getData());
        cbCategoria.setValue(despesa.getCategoria());
    }

    private void adicionarDespesa() {
        try {
            if (!validarCampos()) return;

            Despesa despesa = new Despesa(
                    dpDataDespesa.getValue(),
                    txtDescricao.getText(),
                    Double.parseDouble(txtValor.getText().replace(",", ".")),
                    cbCategoria.getValue()
            );

            if (DespesaDAO.salvar(despesa)) {
                listaDespesas.add(0, despesa);
                calcularResumo();
                limparCampos();
                mostrarMensagem("Sucesso", "Despesa adicionada!", Alert.AlertType.INFORMATION);
            } else {
                mostrarMensagem("Erro", "Erro ao salvar despesa!", Alert.AlertType.ERROR);
            }

        } catch (NumberFormatException e) {
            mostrarMensagem("Erro", "Valor inválido! Use números.", Alert.AlertType.ERROR);
        }
    }

    private void editarDespesa(Despesa despesa) {
        despesaEditando = despesa;
        preencherCampos(despesa);
        modoEdicao();
        txtDescricao.requestFocus();
    }

    private void atualizarDespesa() {
        try {
            if (!validarCampos()) return;

            despesaEditando.setData(dpDataDespesa.getValue());
            despesaEditando.setDescricao(txtDescricao.getText());
            despesaEditando.setValor(Double.parseDouble(txtValor.getText().replace(",", ".")));
            despesaEditando.setCategoria(cbCategoria.getValue());

            if (DespesaDAO.atualizar(despesaEditando)) {
                tabelaDespesas.refresh();
                calcularResumo();
                modoAdicionar();
                mostrarMensagem("Sucesso", "Despesa atualizada!", Alert.AlertType.INFORMATION);
            } else {
                mostrarMensagem("Erro", "Erro ao atualizar despesa!", Alert.AlertType.ERROR);
            }

        } catch (NumberFormatException e) {
            mostrarMensagem("Erro", "Valor inválido!", Alert.AlertType.ERROR);
        }
    }

    private void excluirDespesa(Despesa despesa) {
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Confirmar Exclusão");
        confirmacao.setHeaderText("Excluir Despesa");
        confirmacao.setContentText("Tem certeza que deseja excluir esta despesa?\n\n" +
                "Data: " + despesa.getData() + "\n" +
                "Descrição: " + despesa.getDescricao() + "\n" +
                "Valor: " + df.format(despesa.getValor()));

        Optional<ButtonType> resultado = confirmacao.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            if (DespesaDAO.excluir(despesa.getId())) {
                listaDespesas.remove(despesa);
                calcularResumo();
                mostrarMensagem("Sucesso", "Despesa excluída com sucesso!", Alert.AlertType.INFORMATION);
            } else {
                mostrarMensagem("Erro", "Erro ao excluir despesa!", Alert.AlertType.ERROR);
            }
        }
    }

    private boolean validarCampos() {
        if (txtDescricao.getText().trim().isEmpty()) {
            mostrarMensagem("Atenção", "Digite a descrição!", Alert.AlertType.WARNING);
            txtDescricao.requestFocus();
            return false;
        }

        if (txtValor.getText().trim().isEmpty()) {
            mostrarMensagem("Atenção", "Digite o valor!", Alert.AlertType.WARNING);
            txtValor.requestFocus();
            return false;
        }

        try {
            Double.parseDouble(txtValor.getText().replace(",", "."));
        } catch (NumberFormatException e) {
            mostrarMensagem("Erro", "Valor inválido! Use números.", Alert.AlertType.ERROR);
            txtValor.requestFocus();
            return false;
        }

        return true;
    }

    private void calcularResumo() {
        try {
            LocalDate inicio = dpDataInicio.getValue();
            LocalDate fim = dpDataFim.getValue();

            if (inicio == null || fim == null) return;

            double totalDespesas = DespesaDAO.calcularTotalDespesasPeriodo(inicio, fim);
            lblTotalDespesas.setText(df.format(totalDespesas));

            double faturamento = calcularFaturamentoReal(inicio, fim);
            lblFaturamento.setText(df.format(faturamento));

            double lucro = faturamento - totalDespesas;
            lblLucro.setText(df.format(lucro));

            if (lucro >= 0) {
                lblLucro.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
            } else {
                lblLucro.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
            }

        } catch (Exception e) {
            System.out.println("Erro cálculo resumo: " + e.getMessage());
        }
    }

    private double calcularFaturamentoReal(LocalDate inicio, LocalDate fim) {
        double faturamentoTotal = 0.0;

        try {
            for (int apto = 1; apto <= 12; apto++) {
                double faturamentoApto = calcularFaturamentoApartamento(apto, inicio, fim);
                faturamentoTotal += faturamentoApto;
            }

        } catch (Exception e) {
            System.out.println("Erro cálculo faturamento: " + e.getMessage());
        }

        return faturamentoTotal;
    }

    private double calcularFaturamentoApartamento(int apartamento, LocalDate inicio, LocalDate fim) {
        double faturamento = 0.0;
        LocalDate dataAtual = inicio;

        try {
            while (!dataAtual.isAfter(fim)) {
                if (ReservaDAO.buscarReservaPorApartamentoEData(apartamento, dataAtual) != null) {
                    faturamento += calcularValorDiaApartamento(apartamento, dataAtual);
                }
                dataAtual = dataAtual.plusDays(1);
            }

        } catch (Exception e) {
            System.out.println("Erro cálculo apto " + apartamento + ": " + e.getMessage());
        }

        return faturamento;
    }

    private double calcularValorDiaApartamento(int apartamento, LocalDate data) {
        try {
            var reserva = ReservaDAO.buscarReservaPorApartamentoEData(apartamento, data);
            if (reserva != null) {
                double valorDiaria = reserva.getPrecoPorHospede();
                int quantHospedes = reserva.getQuantHospedes();

                double consumo = ConsumoDAO.buscarTotalPorApartamentoEData(apartamento, data);

                return (valorDiaria * quantHospedes) + consumo;
            }

        } catch (Exception e) {
            System.out.println("Erro cálculo valor dia: " + e.getMessage());
        }

        return 0.0;
    }

    private void mostrarMensagem(String titulo, String texto, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(texto);
        alert.showAndWait();
    }
}