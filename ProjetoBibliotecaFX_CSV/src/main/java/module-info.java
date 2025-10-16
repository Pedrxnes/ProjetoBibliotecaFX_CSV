module org.example.projetobibliotecafx {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.projetobibliotecafx to javafx.fxml;
    opens org.example.projetobibliotecafx.controller to javafx.fxml;
    opens org.example.projetobibliotecafx.model to javafx.fxml;
    opens org.example.projetobibliotecafx.view to javafx.fxml;

    exports org.example.projetobibliotecafx;
    exports org.example.projetobibliotecafx.controller;
    exports org.example.projetobibliotecafx.model;
    exports org.example.projetobibliotecafx.view;
}