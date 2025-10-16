package org.example.projetobibliotecafx.controller;

import org.example.projetobibliotecafx.model.CSVHandler;
import org.example.projetobibliotecafx.model.Livro;

import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class LivroCRUDController {
    private TextField tituloField;
    private TextField autorField;
    private TextField isbnField;
    private TextArea sinopseField;
    private TableView<Livro> table;
    private ObservableList<Livro> livros;

    public LivroCRUDController(TextField tituloField, TextField autorField, TextField isbnField, TextArea sinopseField,
                               TableView<Livro> table, ObservableList<Livro> livros) {
        this.tituloField = tituloField;
        this.autorField = autorField;
        this.isbnField = isbnField;
        this.sinopseField = sinopseField;
        this.table = table;
        this.livros = livros;

        carregarLivrosDoCSV();
    }

    public void cadastrarLivro() {
        Livro novoLivro = new Livro(
                tituloField.getText(),
                autorField.getText(),
                isbnField.getText(),
                sinopseField.getText()
        );
        livros.add(novoLivro);
        salvarLivrosNoCSV();
        limparCampos();
    }

    public void atualizarLivro() {
        Livro livroSelecionado = table.getSelectionModel().getSelectedItem();
        if (livroSelecionado != null) {
            livroSelecionado.setTitulo(tituloField.getText());
            livroSelecionado.setAutor(autorField.getText());
            livroSelecionado.setIsbn(isbnField.getText());
            livroSelecionado.setSinopse(sinopseField.getText());
            table.refresh();
            salvarLivrosNoCSV();
            limparCampos();
        }
    }

    public void excluirLivro() {
        Livro livroSelecionado = table.getSelectionModel().getSelectedItem();
        if (livroSelecionado != null) {
            livros.remove(livroSelecionado);
            salvarLivrosNoCSV();
            limparCampos();
        }
    }

    private void limparCampos() {
        tituloField.clear();
        autorField.clear();
        isbnField.clear();
        sinopseField.clear();
    }

    private void carregarLivrosDoCSV() {
        livros.clear();
        livros.addAll(CSVHandler.carregarLivros());
    }

    private void salvarLivrosNoCSV() {
        CSVHandler.salvarLivros(livros);
    }
}