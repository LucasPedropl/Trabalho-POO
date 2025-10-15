package controller;

import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Livro;

public class ControllerLivro {

    private ArrayList<Livro> listaLivros = new ArrayList<>();
    private final String DIRETORIO_DADOS = "dados";
    private final String NOME_ARQUIVO = DIRETORIO_DADOS + File.separator + "livros.dat";

    public ControllerLivro() {
        carregarLivrosDoArquivo();
    }

    public boolean adicionarLivro(Livro livro) {
        if (consultarLivro(livro.getIsbn()) == null) {
            listaLivros.add(livro);
            salvarLivrosNoArquivo();
            return true;
        }
        return false;
    }

    public Livro consultarLivro(String isbn) {
        for (Livro l : listaLivros) {
            if (l.getIsbn().equalsIgnoreCase(isbn)) {
                return l;
            }
        }
        return null;
    }

    public boolean atualizarLivro(String isbn, Livro dadosNovos) {
        Livro livroExistente = consultarLivro(isbn);
        if (livroExistente != null) {
            livroExistente.setTitulo(dadosNovos.getTitulo());
            livroExistente.setAutor(dadosNovos.getAutor());
            livroExistente.setEditora(dadosNovos.getEditora());
            livroExistente.setAnoPublicacao(dadosNovos.getAnoPublicacao());
            salvarLivrosNoArquivo();
            return true;
        }
        return false;
    }

    public boolean removerLivro(String isbn) {
        Livro livroParaRemover = consultarLivro(isbn);
        if (livroParaRemover != null) {
            listaLivros.remove(livroParaRemover);
            salvarLivrosNoArquivo();
            return true;
        }
        return false;
    }

    public ArrayList<Livro> getListaLivros() {
        return listaLivros;
    }

    private void salvarLivrosNoArquivo() {
        File diretorio = new File(DIRETORIO_DADOS);
        if (!diretorio.exists()) {
            diretorio.mkdirs();
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(NOME_ARQUIVO))) {
            oos.writeObject(listaLivros);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao salvar livros no arquivo binário: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    private void carregarLivrosDoArquivo() {
        File arquivo = new File(NOME_ARQUIVO);
        if (!arquivo.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(NOME_ARQUIVO))) {
            listaLivros = (ArrayList<Livro>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar livros do arquivo binário: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
            listaLivros = new ArrayList<>();
        }
    }
}
