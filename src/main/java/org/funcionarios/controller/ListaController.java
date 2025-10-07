package org.funcionarios.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.funcionarios.DAO.FuncionarioDAO;
import org.funcionarios.model.Funcionario;

public class ListaController {

    @FXML
    private TextField txtBuscaCpf;
    @FXML
    private TableView<Funcionario> tabelaFuncionarios;
    @FXML
    private TableColumn<Funcionario, String> colNome;
    @FXML
    private TableColumn<Funcionario, String> colCpf;
    @FXML
    private TableColumn<Funcionario, String> colCargo;
    @FXML
    private TableColumn<Funcionario, Double> colSalario;
    @FXML
    private TableColumn<Funcionario, String> colBairro;
    @FXML
    private TableColumn<Funcionario, String> colCidade;

    private FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
    private ObservableList<Funcionario> listaFuncionarios;

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(f -> new SimpleStringProperty(f.getValue().getNome()));
        colCpf.setCellValueFactory(f -> new SimpleStringProperty(f.getValue().getCpf()));
        colCargo.setCellValueFactory(f -> new SimpleStringProperty(f.getValue().getCargo()));
        colSalario.setCellValueFactory(f -> f.getValue().salarioProperty().asObject());
        colBairro.setCellValueFactory(f -> new SimpleStringProperty(f.getValue().getEndereco().getBairro()));
        colCidade.setCellValueFactory(f -> new SimpleStringProperty(f.getValue().getEndereco().getCidade()));

        carregarTabela();
    }

    private void carregarTabela() {
        listaFuncionarios = FXCollections.observableArrayList(funcionarioDAO.listar());
        tabelaFuncionarios.setItems(listaFuncionarios);
    }

    @FXML
    private void buscar() {
        String cpf = txtBuscaCpf.getText();
        Funcionario f = listaFuncionarios.stream()
                .filter(func -> func.getCpf().equals(cpf))
                .findFirst()
                .orElse(null);

        if (f != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Funcionário encontrado");
            alert.setContentText(
                    "Nome: " + f.getNome() +
                            "\nBairro: " + f.getEndereco().getBairro() +
                            "\nCidade: " + f.getEndereco().getCidade()
            );
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Funcionário não encontrado!");
            alert.showAndWait();
        }
    }

    @FXML
    private void excluir() {
        String cpf = txtBuscaCpf.getText();
        Funcionario f = listaFuncionarios.stream()
                .filter(func -> func.getCpf().equals(cpf))
                .findFirst()
                .orElse(null);

        if (f != null) {
            funcionarioDAO.excluir(f); // ⚡ Exclui também do CSV
            listaFuncionarios.remove(f);
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Funcionário não encontrado!");
            alert.showAndWait();
        }
    }

    @FXML
    private void voltar(ActionEvent actionEvent) {
        tabelaFuncionarios.getScene().getWindow().hide();
    }
}
