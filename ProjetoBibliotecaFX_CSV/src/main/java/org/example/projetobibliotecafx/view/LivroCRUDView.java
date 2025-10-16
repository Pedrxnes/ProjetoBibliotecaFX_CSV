package org.example.projetobibliotecafx.view;

import org.example.projetobibliotecafx.model.Livro;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LivroCRUDView {
    private TableView<Livro> table;
    private TextField tituloField;
    private TextField autorField;
    private TextField isbnField;
    private TextArea sinopseField;
    private ObservableList<Livro> livros;
    private Button cadastrarBotao;
    private Button atualizarBotao;
    private Button excluirBotao;

    public void start(Stage stage) {
        Label tituloLabel = new Label("Título:");
        tituloField = new TextField();

        Label autorLabel = new Label("Autor:");
        autorField = new TextField();

        Label isbnLabel = new Label("ISBN:");
        isbnField = new TextField();

        Label sinopseLabel = new Label("Sinopse:");
        sinopseField = new TextArea();
        sinopseField.setPrefRowCount(3);
        sinopseField.setWrapText(true);

        cadastrarBotao = new Button("Cadastrar Novo Livro");
        atualizarBotao = new Button("Atualizar Livro");
        excluirBotao = new Button("Excluir Livro");
        Label labelCreditos = new Label("Projeto desenvolvido por: Pedro Antônio Milhomem de Lavor");

        atualizarBotao.setDisable(true);

        HBox botoesBox = new HBox(10);
        botoesBox.getChildren().addAll(cadastrarBotao, atualizarBotao, excluirBotao);

        TextField buscarField = new TextField();
        buscarField.setPromptText("Digite para buscar...");

        table = new TableView<>();
        livros = FXCollections.observableArrayList();
        table.setItems(livros);

        TableColumn<Livro, String> tituloColumn = new TableColumn<>("Título");
        tituloColumn.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        tituloColumn.setPrefWidth(150);

        TableColumn<Livro, String> autorColumn = new TableColumn<>("Autor");
        autorColumn.setCellValueFactory(new PropertyValueFactory<>("autor"));
        autorColumn.setPrefWidth(150);

        TableColumn<Livro, String> isbnColumn = new TableColumn<>("ISBN");
        isbnColumn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        isbnColumn.setPrefWidth(100);

        TableColumn<Livro, String> sinopseColumn = new TableColumn<>("Sinopse");
        sinopseColumn.setCellValueFactory(new PropertyValueFactory<>("sinopse"));
        sinopseColumn.setPrefWidth(300);

        sinopseColumn.setCellFactory(tc -> {
            TableCell<Livro, String> cell = new TableCell<>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                        setGraphic(null);
                    } else {
                        Label label = new Label(item);
                        label.setWrapText(true);
                        label.setMaxWidth(300); // Largura máxima para forçar quebra
                        label.setPrefHeight(Region.USE_COMPUTED_SIZE);
                        setGraphic(label);
                    }
                }
            };
            return cell;
        });

        table.getColumns().addAll(tituloColumn, autorColumn, isbnColumn, sinopseColumn);

        VBox vbox = new VBox(5, tituloLabel, tituloField, autorLabel, autorField, isbnLabel, isbnField,
                sinopseLabel, sinopseField, botoesBox, buscarField, table, labelCreditos);

        Scene scene = new Scene(vbox, 800, 600);
        stage.setScene(scene);
        stage.setTitle("CRUD de Livros - Padrão MVC");
        stage.show();
    }

    public TextField getTituloField() { return tituloField; }
    public TextField getAutorField() { return autorField; }
    public TextField getIsbnField() { return isbnField; }
    public TextArea getSinopseField() { return sinopseField; }
    public TableView<Livro> getTable() { return table; }
    public ObservableList<Livro> getLivros() { return livros; }
    public Button getCadastrarBotao() { return cadastrarBotao; }
    public Button getAtualizarBotao() { return atualizarBotao; }
    public Button getExcluirBotao() { return excluirBotao; }
}