package org.funcionarios.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class MainController {

    // Abrir tela de cadastro
    public void abrirCadastro() {
        try {
            // Caminho absoluto ou relativo ao projeto
            File fxmlFile = new File("src/main/java/org/funcionarios/view/CadastroFuncionario.fxml");

            // Cria o FXMLLoader com a URL do arquivo
            FXMLLoader loader = new FXMLLoader(fxmlFile.toURI().toURL());

            Parent root = loader.load();

            // Cria nova janela
            Stage stage = new Stage();
            stage.setTitle("Cadastro de Funcionário");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Abrir tela de lista
    public void abrirLista() {
        try {
            File fxmlFile = new File("src/main/java/org/funcionarios/view/ListaFuncionarios.fxml");
            FXMLLoader loader = new FXMLLoader(fxmlFile.toURI().toURL());

            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Lista de Funcionários");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void sair() {
        System.exit(0);
    }
}
