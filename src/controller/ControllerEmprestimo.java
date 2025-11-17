
package controller;

import java.util.ArrayList;
import model.Emprestimo;
import dao.EmprestimoDAO;

public class ControllerEmprestimo {

    private final EmprestimoDAO emprestimoDAO;
    private final ControllerLivro controllerLivro;
    private final ControllerLeitor controllerLeitor;

    public ControllerEmprestimo(ControllerLivro ctrlLivro, ControllerLeitor ctrlLeitor) {
        this.controllerLivro = ctrlLivro;
        this.controllerLeitor = ctrlLeitor;
        this.emprestimoDAO = new EmprestimoDAO();
    }

    public String registrarEmprestimo(Emprestimo emprestimo) {

        if (controllerLivro.consultarLivro(emprestimo.getIdLivroIsbn()) == null) {
            return "Livro com o ISBN informado não encontrado.";
        }

        if (controllerLeitor.consultarLeitor(emprestimo.getIdLeitorCpf()) == null) {
            return "Leitor com o CPF informado não encontrado.";
        }

        return emprestimoDAO.registrarEmprestimo(emprestimo);
    }

    public boolean registrarDevolucao(String idEmprestimo, String dataDevolucao) {
        return emprestimoDAO.registrarDevolucao(idEmprestimo, dataDevolucao);
    }

    public ArrayList<Emprestimo> getListaEmprestimos() {
        return emprestimoDAO.getListaEmprestimos();
    }

    public String getStatusEmprestimo(Emprestimo emp) {
        boolean livroOk = controllerLivro.consultarLivro(emp.getIdLivroIsbn()) != null;
        boolean leitorOk = controllerLeitor.consultarLeitor(emp.getIdLeitorCpf()) != null;

        if (livroOk && leitorOk)
            return "OK";
        if (!livroOk && !leitorOk)
            return "Livro e Leitor Excluídos";
        if (!livroOk)
            return "Livro Excluído";
        return "Leitor Excluído";
    }
}