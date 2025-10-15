package controller;

import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Leitor;

public class ControllerLeitor {

    private ArrayList<Leitor> listaLeitores = new ArrayList<>();
    private final String DIRETORIO_DADOS = "dados";
    private final String NOME_ARQUIVO = DIRETORIO_DADOS + File.separator + "leitores.dat";

    public ControllerLeitor() {
        carregarLeitoresDoArquivo();
    }

    public boolean adicionarLeitor(Leitor leitor) {
        if (consultarLeitor(leitor.getCpf()) == null) {
            listaLeitores.add(leitor);
            salvarLeitoresNoArquivo();
            return true;
        }
        return false;
    }

    public Leitor consultarLeitor(String cpf) {
        for (Leitor leitor : listaLeitores) {
            if (leitor.getCpf().equalsIgnoreCase(cpf)) {
                return leitor;
            }
        }
        return null;
    }

    public boolean atualizarLeitor(String cpf, Leitor dadosNovos) {
        Leitor leitorExistente = consultarLeitor(cpf);
        if (leitorExistente != null) {
            leitorExistente.setNome(dadosNovos.getNome());
            leitorExistente.setEndereco(dadosNovos.getEndereco());
            leitorExistente.setTelefone(dadosNovos.getTelefone());
            leitorExistente.setEmail(dadosNovos.getEmail());
            salvarLeitoresNoArquivo();
            return true;
        }
        return false;
    }

    public boolean removerLeitor(String cpf) {
        Leitor leitorParaRemover = consultarLeitor(cpf);
        if (leitorParaRemover != null) {
            listaLeitores.remove(leitorParaRemover);
            salvarLeitoresNoArquivo();
            return true;
        }
        return false;
    }

    public ArrayList<Leitor> getListaLeitores() {
        return listaLeitores;
    }

    private void salvarLeitoresNoArquivo() {
        File diretorio = new File(DIRETORIO_DADOS);
        if (!diretorio.exists()) {
            diretorio.mkdirs();
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(NOME_ARQUIVO))) {
            oos.writeObject(listaLeitores);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao salvar leitores no arquivo binário: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    private void carregarLeitoresDoArquivo() {
        File arquivo = new File(NOME_ARQUIVO);
        if (!arquivo.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(NOME_ARQUIVO))) {
            listaLeitores = (ArrayList<Leitor>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar leitores do arquivo binário: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
            listaLeitores = new ArrayList<>();
        }
    }
}
