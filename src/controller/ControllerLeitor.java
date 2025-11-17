
package controller;

import java.util.ArrayList;
import model.Leitor;
import dao.LeitorDAO;

public class ControllerLeitor {

    private final LeitorDAO leitorDAO;

    public ControllerLeitor() {
        this.leitorDAO = new LeitorDAO();
    }

    public boolean adicionarLeitor(Leitor leitor) {
        return leitorDAO.adicionarLeitor(leitor);
    }

    public Leitor consultarLeitor(String cpf) {
        return leitorDAO.consultarLeitor(cpf);
    }

    public boolean atualizarLeitor(String cpf, Leitor dadosNovos) {
        dadosNovos.setCpf(cpf);
        return leitorDAO.atualizarLeitor(dadosNovos);
    }

    public boolean removerLeitor(String cpf) {
        return leitorDAO.removerLeitor(cpf);
    }

    public ArrayList<Leitor> getListaLeitores() {
        return leitorDAO.getListaLeitores();
    }
}