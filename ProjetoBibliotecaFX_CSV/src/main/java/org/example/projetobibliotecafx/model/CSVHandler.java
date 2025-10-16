package org.example.projetobibliotecafx.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class CSVHandler {
    private static final String ARQUIVO_CSV = "livros.csv";

    public static void salvarLivros(ObservableList<Livro> livros) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_CSV))) {
            writer.write("Título,Autor,ISBN,Sinopse");
            writer.newLine();

            for (Livro livro : livros) {
                writer.write(escapeCSV(livro.getTitulo()) + "," +
                        escapeCSV(livro.getAutor()) + "," +
                        escapeCSV(livro.getIsbn()) + "," +
                        escapeCSV(livro.getSinopse()));
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar arquivo CSV: " + e.getMessage());
        }
    }

    public static ObservableList<Livro> carregarLivros() {
        ObservableList<Livro> livros = FXCollections.observableArrayList();

        if (!Files.exists(Paths.get(ARQUIVO_CSV))) {
            return livros;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO_CSV))) {
            String linha = reader.readLine(); // Pula o cabeçalho

            while ((linha = reader.readLine()) != null) {
                String[] dados = parseCSVLine(linha);
                if (dados.length >= 4) {
                    Livro livro = new Livro(
                            unescapeCSV(dados[0]),
                            unescapeCSV(dados[1]),
                            unescapeCSV(dados[2]),
                            unescapeCSV(dados[3])
                    );
                    livros.add(livro);
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao carregar arquivo CSV: " + e.getMessage());
        }

        return livros;
    }

    private static String escapeCSV(String valor) {
        if (valor == null) return "";
        if (valor.contains(",") || valor.contains("\"")) {
            return "\"" + valor.replace("\"", "\"\"") + "\"";
        }
        return valor;
    }

    private static String unescapeCSV(String valor) {
        if (valor.startsWith("\"") && valor.endsWith("\"")) {
            valor = valor.substring(1, valor.length() - 1);
            valor = valor.replace("\"\"", "\"");
        }
        return valor;
    }

    private static String[] parseCSVLine(String linha) {
        return linha.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)");
    }
}