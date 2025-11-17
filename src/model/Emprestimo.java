
package model;

import java.io.Serializable;
import java.util.UUID;

public class Emprestimo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String idEmprestimo;
    private String idLivroIsbn;
    private String idLeitorCpf;
    private String dataEmprestimo;
    private String dataDevolucao;

    public Emprestimo(String idLivroIsbn, String idLeitorCpf, String dataEmprestimo) {
        this.idEmprestimo = UUID.randomUUID().toString();
        this.idLivroIsbn = idLivroIsbn;
        this.idLeitorCpf = idLeitorCpf;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = "Pendente";
    }

    public Emprestimo(String id, String isbn, String cpf, String dtEmprestimo, String dtDevolucao) {
        this.idEmprestimo = id;
        this.idLivroIsbn = isbn;
        this.idLeitorCpf = cpf;
        this.dataEmprestimo = dtEmprestimo;
        this.dataDevolucao = dtDevolucao;
    }

    public String getIdEmprestimo() {
        return idEmprestimo;
    }

    public String getIdLivroIsbn() {
        return idLivroIsbn;
    }

    public String getIdLeitorCpf() {
        return idLeitorCpf;
    }

    public String getDataEmprestimo() {
        return dataEmprestimo;
    }

    public String getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(String dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    @Override
    public String toString() {
        return "Emprestimo{" + "idEmprestimo=" + idEmprestimo + ", idLivroIsbn=" + idLivroIsbn + ", idLeitorCpf="
                + idLeitorCpf + ", dataEmprestimo=" + dataEmprestimo + ", dataDevolucao=" + dataDevolucao + '}';
    }
}