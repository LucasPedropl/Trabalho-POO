
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Livro;
import util.JDBCUtil;

public class LivroDAO {

    public boolean adicionarLivro(Livro livro) {
        if (consultarLivro(livro.getIsbn()) != null) {
            return false;
        }
        String sql = "INSERT INTO Livro (isbn, titulo, autor, editora, anoPublicacao) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, livro.getIsbn());
            pstmt.setString(2, livro.getTitulo());
            pstmt.setString(3, livro.getAutor());
            pstmt.setString(4, livro.getEditora());
            pstmt.setInt(5, livro.getAnoPublicacao());
            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao adicionar livro: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public Livro consultarLivro(String isbn) {
        String sql = "SELECT * FROM Livro WHERE isbn = ?";
        Livro livro = null;
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, isbn);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    livro = new Livro(
                            rs.getString("titulo"),
                            rs.getString("autor"),
                            rs.getString("isbn"),
                            rs.getString("editora"),
                            rs.getInt("anoPublicacao"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao consultar livro: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
        }
        return livro;
    }

    public boolean atualizarLivro(Livro livro) {
        String sql = "UPDATE Livro SET titulo = ?, autor = ?, editora = ?, anoPublicacao = ? WHERE isbn = ?";
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, livro.getTitulo());
            pstmt.setString(2, livro.getAutor());
            pstmt.setString(3, livro.getEditora());
            pstmt.setInt(4, livro.getAnoPublicacao());
            pstmt.setString(5, livro.getIsbn());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao atualizar livro: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean removerLivro(String isbn) {
        String sql = "DELETE FROM Livro WHERE isbn = ?";
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, isbn);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao remover livro: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public ArrayList<Livro> getListaLivros() {
        String sql = "SELECT * FROM Livro";
        ArrayList<Livro> lista = new ArrayList<>();
        try (Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Livro livro = new Livro(
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("isbn"),
                        rs.getString("editora"),
                        rs.getInt("anoPublicacao"));
                lista.add(livro);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar lista de livros: " + e.getMessage(),
                    "Erro de SQL", JOptionPane.ERROR_MESSAGE);
        }
        return lista;
    }
}