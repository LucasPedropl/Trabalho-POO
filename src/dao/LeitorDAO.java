
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Leitor;
import util.JDBCUtil;

public class LeitorDAO {

    public boolean adicionarLeitor(Leitor leitor) {
        if (consultarLeitor(leitor.getCpf()) != null) {
            return false;
        }
        String sql = "INSERT INTO Leitor (nome, cpf, endereco, telefone, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, leitor.getNome());
            pstmt.setString(2, leitor.getCpf());
            pstmt.setString(3, leitor.getEndereco());
            pstmt.setString(4, leitor.getTelefone());
            pstmt.setString(5, leitor.getEmail());
            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao adicionar leitor: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public Leitor consultarLeitor(String cpf) {
        String sql = "SELECT * FROM Leitor WHERE cpf = ?";
        Leitor leitor = null;
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cpf);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    leitor = new Leitor(
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("endereco"),
                            rs.getString("telefone"),
                            rs.getString("email"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao consultar leitor: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
        }
        return leitor;
    }

    public boolean atualizarLeitor(Leitor leitor) {
        String sql = "UPDATE Leitor SET nome = ?, endereco = ?, telefone = ?, email = ? WHERE cpf = ?";
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, leitor.getNome());
            pstmt.setString(2, leitor.getEndereco());
            pstmt.setString(3, leitor.getTelefone());
            pstmt.setString(4, leitor.getEmail());
            pstmt.setString(5, leitor.getCpf());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao atualizar leitor: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean removerLeitor(String cpf) {
        String sql = "DELETE FROM Leitor WHERE cpf = ?";
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cpf);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao remover leitor: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public ArrayList<Leitor> getListaLeitores() {
        String sql = "SELECT * FROM Leitor";
        ArrayList<Leitor> lista = new ArrayList<>();
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Leitor leitor = new Leitor(
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("endereco"),
                        rs.getString("telefone"),
                        rs.getString("email"));
                lista.add(leitor);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar lista de leitores: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
        }
        return lista;
    }
}