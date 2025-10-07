module org.funcionarios {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;

    // Permitir reflexão para FXML e PropertyValueFactory
    opens org.funcionarios.model to javafx.base;
    opens org.funcionarios.controller to javafx.fxml;

    // Exportar pacotes para visibilidade pública e JavaFX
    exports org.funcionarios;            // <-- necessário para Main
    exports org.funcionarios.model;
    exports org.funcionarios.controller;
}
