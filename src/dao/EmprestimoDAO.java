
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Emprestimo;
import util.JDBCUtil;

public class EmprestimoDAO {

    public String registrarEmprestimo(Emprestimo emprestimo) {
        String sql = "INSERT INTO Emprestimo (idEmprestimo, idLivroIsbn, idLeitorCpf, dataEmprestimo, dataDevolucao) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, emprestimo.getIdEmprestimo());
            pstmt.setString(2, emprestimo.getIdLivroIsbn());
            pstmt.setString(3, emprestimo.getIdLeitorCpf());
            pstmt.setString(4, emprestimo.getDataEmprestimo());
            pstmt.setString(5, emprestimo.getDataDevolucao());
            pstmt.executeUpdate();
            return "";

        } catch (SQLIntegrityConstraintViolationException e) {
            return "Erro de integridade: Verifique se o Leitor e o Livro existem.";
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao registrar empréstimo: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
            return "Erro de SQL: " + e.getMessage();
        }
    }

    public boolean registrarDevolucao(String idEmprestimo, String dataDevolucao) {
        String sql = "UPDATE Emprestimo SET dataDevolucao = ? WHERE idEmprestimo = ?";
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dataDevolucao);
            pstmt.setString(2, idEmprestimo);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao registrar devolução: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public ArrayList<Emprestimo> getListaEmprestimos() {
        String sql = "SELECT * FROM Emprestimo";
        ArrayList<Emprestimo> lista = new ArrayList<>();
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Emprestimo emp = new Emprestimo(
                        rs.getString("idEmprestimo"),
                        rs.getString("idLivroIsbn"),
                        rs.getString("idLeitorCpf"),
                        rs.getString("dataEmprestimo"),
                        rs.getString("dataDevolucao"));
                lista.add(emp);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar lista de empréstimos: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
        }
        return lista;
    }
}