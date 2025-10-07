package org.funcionarios.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import org.funcionarios.DAO.FuncionarioDAO;
import org.funcionarios.model.Endereco;
import org.funcionarios.model.Funcionario;

public class CadastroController {

    @FXML
    private TextField txtNome;
    @FXML
    private TextField txtCpf;
    @FXML
    private TextField txtCargo;
    @FXML
    private TextField txtSalario;
    @FXML
    private TextField txtNascimento;
    @FXML
    private TextField txtContrato;
    @FXML
    private TextField txtBairro;
    @FXML
    private TextField txtCidade;

    private FuncionarioDAO dao = new FuncionarioDAO();

    @FXML
    private void salvar(ActionEvent event) {
        try {
            Endereco endereco = new Endereco(txtBairro.getText(), txtCidade.getText());
            Funcionario f = new Funcionario(
                    txtNome.getText(),
                    txtCpf.getText(),
                    txtCargo.getText(),
                    Double.parseDouble(txtSalario.getText()),  // ⚡ Corrigido
                    txtNascimento.getText(),
                    txtContrato.getText(),
                    endereco
            );
            dao.salvar(f);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Sucesso");
            alert.setContentText("Funcionário cadastrado com sucesso!");
            alert.showAndWait();

            limparCampos();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("Erro");
            alert.setContentText("Salário inválido!");
            alert.showAndWait();
        }
    }

    @FXML
    private void cancelar(ActionEvent event) {
        // Fecha a janela atual
        txtNome.getScene().getWindow().hide();
    }

    private void limparCampos() {
        txtNome.clear();
        txtCpf.clear();
        txtCargo.clear();
        txtSalario.clear();
        txtNascimento.clear();
        txtContrato.clear();
        txtBairro.clear();
        txtCidade.clear();
    }
}
