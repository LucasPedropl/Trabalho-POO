package controller;

import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Emprestimo;

public class ControllerEmprestimo {

    private ArrayList<Emprestimo> listaEmprestimos = new ArrayList<>();
    private final ControllerLivro controllerLivro;
    private final ControllerLeitor controllerLeitor;
    private final String DIRETORIO_DADOS = "dados";
    private final String NOME_ARQUIVO = DIRETORIO_DADOS + File.separator + "emprestimos.dat";

    public ControllerEmprestimo(ControllerLivro ctrlLivro, ControllerLeitor ctrlLeitor) {
        this.controllerLivro = ctrlLivro;
        this.controllerLeitor = ctrlLeitor;
        carregarEmprestimosDoArquivo();
    }

    public String registrarEmprestimo(Emprestimo emprestimo) {

        if (controllerLivro.consultarLivro(emprestimo.getIdLivroIsbn()) == null) {
            return "Livro com o ISBN informado não encontrado.";
        }

        if (controllerLeitor.consultarLeitor(emprestimo.getIdLeitorCpf()) == null) {
            return "Leitor com o CPF informado não encontrado.";
        }

        listaEmprestimos.add(emprestimo);
        salvarEmprestimosNoArquivo();
        return "";
    }

    public boolean registrarDevolucao(String idEmprestimo, String dataDevolucao) {
        for (Emprestimo e : listaEmprestimos) {
            if (e.getIdEmprestimo().equals(idEmprestimo)) {
                e.setDataDevolucao(dataDevolucao);
                salvarEmprestimosNoArquivo();
                return true;
            }
        }
        return false;
    }

    public ArrayList<Emprestimo> getListaEmprestimos() {
        return listaEmprestimos;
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

    private void salvarEmprestimosNoArquivo() {
        File diretorio = new File(DIRETORIO_DADOS);
        if (!diretorio.exists()) {
            diretorio.mkdirs();
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(NOME_ARQUIVO))) {
            oos.writeObject(listaEmprestimos);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao salvar empréstimos no arquivo binário: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    private void carregarEmprestimosDoArquivo() {
        File arquivo = new File(NOME_ARQUIVO);
        if (!arquivo.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(NOME_ARQUIVO))) {
            listaEmprestimos = (ArrayList<Emprestimo>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar empréstimos do arquivo binário: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
            listaEmprestimos = new ArrayList<>();
        }
    }
}
