
package controller;

import java.util.ArrayList;
import model.Livro;
import dao.LivroDAO;

public class ControllerLivro {

    private final LivroDAO livroDAO;

    public ControllerLivro() {
        this.livroDAO = new LivroDAO();
    }

    public boolean adicionarLivro(Livro livro) {
        return livroDAO.adicionarLivro(livro);
    }

    public Livro consultarLivro(String isbn) {
        return livroDAO.consultarLivro(isbn);
    }

    public boolean atualizarLivro(String isbn, Livro dadosNovos) {
        dadosNovos.setIsbn(isbn);
        return livroDAO.atualizarLivro(dadosNovos);
    }

    public boolean removerLivro(String isbn) {
        return livroDAO.removerLivro(isbn);
    }

    public ArrayList<Livro> getListaLivros() {
        return livroDAO.getListaLivros();
    }
}