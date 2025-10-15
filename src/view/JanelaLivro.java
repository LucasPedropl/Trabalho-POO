package view;

import controller.ControllerLivro;
import controller.Validador;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Livro;

public class JanelaLivro extends javax.swing.JFrame {

    private final ControllerLivro controller;
    private final DefaultTableModel tableModel;
    private boolean validacoesAtivas = true;

    public JanelaLivro() {
        initComponents();
        this.controller = new ControllerLivro();
        this.tableModel = (DefaultTableModel) jTable_Livros.getModel();

        // Configura placeholders para os campos
        configurarPlaceholders();

        // Carrega os livros na inicialização
        atualizarTabela();
    }

    /**
     * Configura placeholders para os campos de texto
     */
    private void configurarPlaceholders() {
        configurarPlaceholder(jText_ISBN, "Ex: 1");
        configurarPlaceholder(jText_Autor, "Ex: João");
        configurarPlaceholder(jText_Publicacao, "Ex: 2007");
        configurarPlaceholder(jText_Editora, "Ex: Alta Books");
        configurarPlaceholder(jText_Titulo, "Ex: Harry Potter");
    }

    /**
     * Configura placeholder para um campo de texto específico
     */
    private void configurarPlaceholder(javax.swing.JTextField campo, String placeholder) {
        campo.setText(placeholder);
        campo.setForeground(java.awt.Color.GRAY);

        campo.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (campo.getText().equals(placeholder)) {
                    campo.setText("");
                    campo.setForeground(java.awt.Color.BLACK);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (campo.getText().isEmpty()) {
                    campo.setText(placeholder);
                    campo.setForeground(java.awt.Color.GRAY);
                }
            }
        });
    }

    /**
     * Obtém o valor real do campo, desconsiderando placeholders
     */
    private String obterValorCampo(javax.swing.JTextField campo, String placeholder) {
        String texto = campo.getText();
        if (texto.equals(placeholder) || campo.getForeground().equals(java.awt.Color.GRAY)) {
            return "";
        }
        return texto;
    }

    /**
     * Atualiza a JTable com a lista de livros do controller.
     */
    private void atualizarTabela() {
        // Limpa a tabela
        tableModel.setRowCount(0);

        // Preenche a tabela com os dados da lista de livros
        for (Livro livro : controller.getListaLivros()) {
            Object[] linha = {
                    livro.getIsbn(),
                    livro.getTitulo(),
                    livro.getAutor(),
                    livro.getEditora(),
                    livro.getAnoPublicacao()
            };
            tableModel.addRow(linha);
        }
    }

    /**
     * Limpa todos os campos de texto do formulário.
     */
    private void limparCampos() {
        configurarPlaceholder(jText_ISBN, "Ex: 1");
        configurarPlaceholder(jText_Titulo, "Ex: Harry Potter");
        configurarPlaceholder(jText_Autor, "Ex: João");
        configurarPlaceholder(jText_Editora, "Ex: Alta Books");
        configurarPlaceholder(jText_Publicacao, "Ex: 2007");
        jText_ISBN.setEditable(true); // Garante que o campo ISBN seja editável ao limpar
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel_Gerenciamento = new javax.swing.JLabel();
        jLabel_ISBN = new javax.swing.JLabel();
        jText_ISBN = new javax.swing.JTextField();
        jLabel_Autor = new javax.swing.JLabel();
        jText_Autor = new javax.swing.JTextField();
        jLabel_Publicacao = new javax.swing.JLabel();
        jText_Publicacao = new javax.swing.JTextField();
        jText_Editora = new javax.swing.JTextField();
        jLabel_Titulo = new javax.swing.JLabel();
        jText_Titulo = new javax.swing.JTextField();
        jLabel_Editora = new javax.swing.JLabel();
        jButton_Consultar = new javax.swing.JButton();
        jButton_Cadastrar = new javax.swing.JButton();
        jButton_Limpar = new javax.swing.JButton();
        jButton_Editar = new javax.swing.JButton();
        jButton_Remover = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_Livros = new javax.swing.JTable();
        jLabel_Livros_Cadastrados = new javax.swing.JLabel();
        jToggle_Validacoes = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel_Gerenciamento.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel_Gerenciamento.setText("Gerenciamento de Livros");

        jLabel_ISBN.setText("ISBN (Identificador)");

        jLabel_Autor.setText("Autor");

        jLabel_Publicacao.setText("Ano de Publicação");

        jLabel_Titulo.setText("Titulo");

        jLabel_Editora.setText("Editora");

        jButton_Consultar.setText("Consultar por ISBN");
        jButton_Consultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_ConsultarActionPerformed(evt);
            }
        });

        jButton_Cadastrar.setText("Cadastrar");
        jButton_Cadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_CadastrarActionPerformed(evt);
            }
        });

        jButton_Limpar.setText("Limpar Campos");
        jButton_Limpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_LimparActionPerformed(evt);
            }
        });

        jButton_Editar.setText("Editar");
        jButton_Editar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_EditarActionPerformed(evt);
            }
        });

        jButton_Remover.setText("Remover por ISBN");
        jButton_Remover.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_RemoverActionPerformed(evt);
            }
        });

        jTable_Livros.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {

                },
                new String[] {
                        "ISBN", "Título", "Autor", "Editora", "Ano de Publicação"
                }) {
            boolean[] canEdit = new boolean[] {
                    false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable_Livros);

        jLabel_Livros_Cadastrados.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel_Livros_Cadastrados.setText("Gerenciamento de Livros");

        jToggle_Validacoes.setSelected(true);
        jToggle_Validacoes.setText("Validações ON");
        jToggle_Validacoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggle_ValidacoesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel_Gerenciamento, javax.swing.GroupLayout.Alignment.TRAILING,
                                javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
                                Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(94, 94, 94)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel_Publicacao)
                                                        .addComponent(jText_Publicacao,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE, 318,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel_Autor)
                                                        .addComponent(jText_Autor,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE, 318,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel_ISBN)
                                                        .addComponent(jText_ISBN,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE, 318,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel_Editora)
                                                        .addComponent(jText_Editora,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE, 318,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel_Titulo)
                                                        .addComponent(jText_Titulo,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE, 318,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(99, 99, 99))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addComponent(jButton_Cadastrar,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 149,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(
                                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(jButton_Consultar,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 149,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(
                                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(jButton_Editar,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 149,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(
                                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(jButton_Remover,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 149,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(
                                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(jButton_Limpar,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 149,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addGap(1, 1, 1)
                                                                .addComponent(jScrollPane1,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 769,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                .addContainerGap(93, Short.MAX_VALUE))))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jToggle_Validacoes)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel_Livros_Cadastrados, javax.swing.GroupLayout.DEFAULT_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap()));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(48, 48, 48)
                                .addComponent(jLabel_Gerenciamento)
                                .addGap(39, 39, 39)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel_ISBN)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jText_ISBN, javax.swing.GroupLayout.PREFERRED_SIZE, 49,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel_Autor)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jText_Autor, javax.swing.GroupLayout.PREFERRED_SIZE, 49,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jLabel_Publicacao)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jText_Publicacao, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        49, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel_Titulo)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jText_Titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 49,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel_Editora)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jText_Editora, javax.swing.GroupLayout.PREFERRED_SIZE, 49,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(89, 89, 89)))
                                .addGap(40, 40, 40)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jButton_Consultar, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jButton_Cadastrar, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        48, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jButton_Editar, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jButton_Remover, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jButton_Limpar, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        48, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45,
                                        Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jToggle_Validacoes)
                                        .addComponent(jLabel_Livros_Cadastrados))
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 278,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(49, 49, 49)));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton_CadastrarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_CadastrarActionPerformed
        try {
            String isbn = obterValorCampo(jText_ISBN, "Ex: 1");
            String titulo = obterValorCampo(jText_Titulo, "Ex: Harry Potter");
            String autor = obterValorCampo(jText_Autor, "Ex: João");
            String editora = obterValorCampo(jText_Editora, "Ex: Alta Books");
            String anoTexto = obterValorCampo(jText_Publicacao, "Ex: 2007");

            if (isbn.isEmpty() || titulo.isEmpty() || autor.isEmpty() || editora.isEmpty() || anoTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos os campos devem ser preenchidos.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (validacoesAtivas) {
                if (!Validador.validarISBN(isbn)) {
                    JOptionPane.showMessageDialog(this, "ISBN inválido. Use apenas números (1-13 dígitos).",
                            "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!Validador.validarTextoObrigatorio(titulo)) {
                    JOptionPane.showMessageDialog(this, "Título inválido.", "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!Validador.validarTextoObrigatorio(autor)) {
                    JOptionPane.showMessageDialog(this, "Autor inválido.", "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!Validador.validarTextoObrigatorio(editora)) {
                    JOptionPane.showMessageDialog(this, "Editora inválida.", "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!Validador.validarAno(anoTexto)) {
                    JOptionPane.showMessageDialog(this, "Ano inválido. Use um ano entre 1000 e 2024.",
                            "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            int ano = Integer.parseInt(anoTexto);
            Livro novoLivro = new Livro(titulo, autor, isbn, editora, ano);
            boolean sucesso = controller.adicionarLivro(novoLivro);

            if (sucesso) {
                JOptionPane.showMessageDialog(this, "Livro cadastrado com sucesso!");
                limparCampos();
                atualizarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Já existe um livro com este ISBN.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "O ano de publicação deve ser um número válido.", "Erro de Formato",
                    JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_jButton_CadastrarActionPerformed

    private void jButton_ConsultarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_ConsultarActionPerformed
        String isbn = obterValorCampo(jText_ISBN, "Ex: 1");
        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o ISBN para consultar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Livro livro = controller.consultarLivro(isbn);

        if (livro != null) {
            // Preenche os campos com dados reais (não placeholders)
            jText_Titulo.setText(livro.getTitulo());
            jText_Titulo.setForeground(java.awt.Color.BLACK);

            jText_Autor.setText(livro.getAutor());
            jText_Autor.setForeground(java.awt.Color.BLACK);

            jText_Editora.setText(livro.getEditora());
            jText_Editora.setForeground(java.awt.Color.BLACK);

            jText_Publicacao.setText(String.valueOf(livro.getAnoPublicacao()));
            jText_Publicacao.setForeground(java.awt.Color.BLACK);

            jText_ISBN.setEditable(false); // Trava o campo ISBN após a consulta
        } else {
            JOptionPane.showMessageDialog(this, "Livro não encontrado.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
        }
    }// GEN-LAST:event_jButton_ConsultarActionPerformed

    private void jButton_EditarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_EditarActionPerformed
        try {
            String isbn = obterValorCampo(jText_ISBN, "Ex: 1");
            String titulo = obterValorCampo(jText_Titulo, "Ex: Harry Potter");
            String autor = obterValorCampo(jText_Autor, "Ex: João");
            String editora = obterValorCampo(jText_Editora, "Ex: Alta Books");
            String anoTexto = obterValorCampo(jText_Publicacao, "Ex: 2007");

            if (isbn.isEmpty() || jText_ISBN.isEditable()) {
                JOptionPane.showMessageDialog(this, "Consulte um livro pelo ISBN antes de editar.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (titulo.isEmpty() || autor.isEmpty() || editora.isEmpty() || anoTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos os campos devem ser preenchidos.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (validacoesAtivas) {
                if (!Validador.validarTextoObrigatorio(titulo)) {
                    JOptionPane.showMessageDialog(this, "Título inválido.", "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!Validador.validarTextoObrigatorio(autor)) {
                    JOptionPane.showMessageDialog(this, "Autor inválido.", "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!Validador.validarTextoObrigatorio(editora)) {
                    JOptionPane.showMessageDialog(this, "Editora inválida.", "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!Validador.validarAno(anoTexto)) {
                    JOptionPane.showMessageDialog(this, "Ano inválido. Use um ano entre 1000 e 2024.",
                            "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            int ano = Integer.parseInt(anoTexto);
            Livro dadosNovos = new Livro(titulo, autor, isbn, editora, ano);
            boolean sucesso = controller.atualizarLivro(isbn, dadosNovos);

            if (sucesso) {
                JOptionPane.showMessageDialog(this, "Livro atualizado com sucesso!");
                limparCampos();
                atualizarTabela();
            } else {
                // Esta mensagem teoricamente não deveria aparecer se a lógica de consulta for
                // seguida
                JOptionPane.showMessageDialog(this, "Livro não encontrado para atualização.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "O ano de publicação deve ser um número válido.", "Erro de Formato",
                    JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_jButton_EditarActionPerformed

    private void jButton_RemoverActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_RemoverActionPerformed
        String isbn = obterValorCampo(jText_ISBN, "Ex: 1");
        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite ou consulte o ISBN do livro que deseja remover.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this,
                "Tem certeza que deseja remover o livro com ISBN " + isbn + "?", "Confirmação",
                JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            boolean sucesso = controller.removerLivro(isbn);
            if (sucesso) {
                JOptionPane.showMessageDialog(this, "Livro removido com sucesso!");
                limparCampos();
                atualizarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Livro não encontrado para remoção.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }// GEN-LAST:event_jButton_RemoverActionPerformed

    private void jButton_LimparActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_LimparActionPerformed
        limparCampos();
    }// GEN-LAST:event_jButton_LimparActionPerformed

    private void jToggle_ValidacoesActionPerformed(java.awt.event.ActionEvent evt) {
        validacoesAtivas = jToggle_Validacoes.isSelected();
        jToggle_Validacoes.setText(validacoesAtivas ? "Validações ON" : "Validações OFF");
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException
                | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JanelaLivro.class.getName()).log(java.util.logging.Level.SEVERE, null,
                    ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new JanelaLivro().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_Cadastrar;
    private javax.swing.JButton jButton_Consultar;
    private javax.swing.JButton jButton_Editar;
    private javax.swing.JButton jButton_Limpar;
    private javax.swing.JButton jButton_Remover;
    private javax.swing.JLabel jLabel_Autor;
    private javax.swing.JLabel jLabel_Editora;
    private javax.swing.JLabel jLabel_Gerenciamento;
    private javax.swing.JLabel jLabel_ISBN;
    private javax.swing.JLabel jLabel_Livros_Cadastrados;
    private javax.swing.JLabel jLabel_Publicacao;
    private javax.swing.JLabel jLabel_Titulo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable_Livros;
    private javax.swing.JTextField jText_Autor;
    private javax.swing.JTextField jText_Editora;
    private javax.swing.JTextField jText_ISBN;
    private javax.swing.JTextField jText_Publicacao;
    private javax.swing.JTextField jText_Titulo;
    private javax.swing.JToggleButton jToggle_Validacoes;
    // End of variables declaration//GEN-END:variables
}
