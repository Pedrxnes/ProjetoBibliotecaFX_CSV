package org.example.projetobibliotecafx;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.projetobibliotecafx.view.LivroCRUDView;
import org.example.projetobibliotecafx.controller.LivroCRUDController;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        LivroCRUDView view = new LivroCRUDView();
        view.start(primaryStage);

        LivroCRUDController controller = new LivroCRUDController(
                view.getTituloField(),
                view.getAutorField(),
                view.getIsbnField(),
                view.getSinopseField(),
                view.getTable(),
                view.getLivros()
        );

        view.getCadastrarBotao().setOnAction(e -> controller.cadastrarLivro());
        view.getAtualizarBotao().setOnAction(e -> controller.atualizarLivro());
        view.getExcluirBotao().setOnAction(e -> controller.excluirLivro());

        // Listener para habilitar/desabilitar botões baseado na seleção
        view.getTable().getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            boolean itemSelecionado = newSelection != null;
            view.getAtualizarBotao().setDisable(!itemSelecionado);
            view.getExcluirBotao().setDisable(!itemSelecionado);

            if (itemSelecionado) {
                view.getTituloField().setText(newSelection.getTitulo());
                view.getAutorField().setText(newSelection.getAutor());
                view.getIsbnField().setText(newSelection.getIsbn());
                view.getSinopseField().setText(newSelection.getSinopse());
            } else {
                view.getTituloField().clear();
                view.getAutorField().clear();
                view.getIsbnField().clear();
                view.getSinopseField().clear();
            }
        });

        view.getExcluirBotao().setDisable(true);
    }

    public static void main(String[] args) {
        launch(args);
    }
}