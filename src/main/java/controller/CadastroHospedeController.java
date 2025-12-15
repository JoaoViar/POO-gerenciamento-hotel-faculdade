package controller;

import javafx.scene.control.cell.PropertyValueFactory;
import model.Hospede;
import model.dao.HospedeDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;

public class CadastroHospedeController {

    @FXML
    private TextField txtNome;
    @FXML
    private TextField txtCpf;
    @FXML
    private TextField txtRg;
    @FXML
    private TextField txtTelefone;
    @FXML
    private TextField txtEndereco;
    @FXML
    private DatePicker dpNascimento;
    @FXML
    private TableView<Hospede> tabelaHospedes;
    @FXML
    private TableColumn<Hospede, Integer> colId;
    @FXML
    private TableColumn<Hospede, String> colNome;
    @FXML
    private TableColumn<Hospede, String> colCpf;
    @FXML
    private TableColumn<Hospede, String> colRg;
    @FXML
    private TableColumn<Hospede, String> colTelefone;
    @FXML
    private TableColumn<Hospede, String> colEndereco;
    @FXML
    private TableColumn<Hospede, LocalDate> colDataNascimento;

    private int idSelecionado = -1;

    @FXML
    public void initialize() {
        configurarTabela();
        carregarHospedes();
    }

    private void configurarTabela() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));
        colRg.setCellValueFactory(new PropertyValueFactory<>("rg"));
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        colEndereco.setCellValueFactory(new PropertyValueFactory<>("endereco"));
        colDataNascimento.setCellValueFactory(new PropertyValueFactory<>("dataNascimento"));

        // Seleção na tabela
        tabelaHospedes.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {
                    if (newSelection != null) {
                        selecionarHospede(newSelection);
                    }
                }
        );
    }

    @FXML
    public void salvarHospede() {
        if (!validarCampos()) {
            return;
        }

        Hospede hospede = new Hospede(
                txtNome.getText(),
                txtCpf.getText(),
                txtRg.getText(),
                txtTelefone.getText(),
                txtEndereco.getText(),
                dpNascimento.getValue()
        );

        if (HospedeDAO.salvar(hospede)) {
            carregarHospedes();
            limparCampos();
        } else {
            mostrarAlerta("Erro", "Erro ao cadastrar hóspede.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    public void atualizarHospede() {
        if (idSelecionado == -1) {
            mostrarAlerta("Atenção", "Selecione um hóspede para editar.", Alert.AlertType.WARNING);
            return;
        }

        if (!validarCampos()) {
            return;
        }

        Hospede hospede = new Hospede(
                idSelecionado,
                txtNome.getText(),
                txtCpf.getText(),
                txtRg.getText(),
                txtTelefone.getText(),
                txtEndereco.getText(),
                dpNascimento.getValue()
        );

        if (HospedeDAO.atualizar(hospede)) {
            mostrarAlerta("Sucesso", "Hóspede atualizado com sucesso!", Alert.AlertType.INFORMATION);
            carregarHospedes();
            limparCampos();
            idSelecionado = -1;
        } else {
            mostrarAlerta("Erro", "Erro ao atualizar hóspede.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    public void excluirHospede() {
        Hospede selecionado = tabelaHospedes.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            mostrarAlerta("Atenção", "Selecione um hóspede para excluir.", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Confirmar Exclusão");
        confirmacao.setHeaderText("Excluir Hóspede");
        confirmacao.setContentText("Tem certeza que deseja excluir o hóspede:\n" +
                selecionado.getNome() + "\nCPF: " + selecionado.getCpf());

        if (confirmacao.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            if (HospedeDAO.excluir(selecionado.getId())) {
                carregarHospedes();
                limparCampos();
            } else {
                mostrarAlerta("Erro", "Erro ao excluir hóspede.", Alert.AlertType.ERROR);
            }
        }
    }

    private void selecionarHospede(Hospede hospede) {
        idSelecionado = hospede.getId();
        txtNome.setText(hospede.getNome());
        txtCpf.setText(hospede.getCpf());
        txtRg.setText(hospede.getRg());
        txtTelefone.setText(hospede.getTelefone());
        txtEndereco.setText(hospede.getEndereco());
        dpNascimento.setValue(hospede.getDataNascimento());
    }

    private void limparCampos() {
        txtNome.clear();
        txtCpf.clear();
        txtRg.clear();
        txtTelefone.clear();
        txtEndereco.clear();
        dpNascimento.setValue(null);
        idSelecionado = -1;
        tabelaHospedes.getSelectionModel().clearSelection();
    }

    private void carregarHospedes() {
        tabelaHospedes.getItems().setAll(HospedeDAO.listarObservable());
    }

    private boolean validarCampos() {
        if (txtNome.getText().trim().isEmpty()) {
            mostrarAlerta("Atenção", "Digite o nome do hóspede!", Alert.AlertType.WARNING);
            txtNome.requestFocus();
            return false;
        }

        if (txtCpf.getText().trim().isEmpty()) {
            mostrarAlerta("Atenção", "Digite o CPF do hóspede!", Alert.AlertType.WARNING);
            txtCpf.requestFocus();
            return false;
        }

        if (dpNascimento.getValue() == null) {
            mostrarAlerta("Atenção", "Selecione a data de nascimento!", Alert.AlertType.WARNING);
            dpNascimento.requestFocus();
            return false;
        }

        // Validação básica de CPF (11 dígitos)
        String cpf = txtCpf.getText().replaceAll("[^0-9]", "");
        if (cpf.length() != 11) {
            mostrarAlerta("Atenção", "CPF deve ter 11 dígitos!", Alert.AlertType.WARNING);
            txtCpf.requestFocus();
            return false;
        }

        return true;
    }

    private void mostrarAlerta(String titulo, String mensagem, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}