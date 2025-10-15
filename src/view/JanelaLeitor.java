package view;

import controller.ControllerLeitor;
import controller.Validador;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Leitor;

public class JanelaLeitor extends javax.swing.JFrame {

    private final ControllerLeitor controller;
    private final DefaultTableModel tableModel;
    private boolean validacoesAtivas = true;

    public JanelaLeitor() {
        initComponents();
        this.controller = new ControllerLeitor();
        this.tableModel = (DefaultTableModel) jTable_Leitores.getModel();
        atualizarTabela();
    }

    private void atualizarTabela() {
        tableModel.setRowCount(0);
        for (Leitor leitor : controller.getListaLeitores()) {
            tableModel.addRow(new Object[] {
                    leitor.getCpf(),
                    leitor.getNome(),
                    leitor.getEmail(),
                    leitor.getTelefone(),
                    leitor.getEndereco()
            });
        }
    }

    private void limparCampos() {
        jText_CPF.setText("");
        jText_Nome.setText("");
        jText_Endereco.setText("");
        jText_Telefone.setText("");
        jText_Email.setText("");
        jText_CPF.setEditable(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jText_Endereco = new javax.swing.JTextField();
        jButton_Limpar = new javax.swing.JButton();
        jLabel_Telefone = new javax.swing.JLabel();
        jText_Telefone = new javax.swing.JTextField();
        jButton_Editar = new javax.swing.JButton();
        jLabel_Gerenciamento = new javax.swing.JLabel();
        jText_Email = new javax.swing.JTextField();
        jButton_Remover = new javax.swing.JButton();
        jLabel_CPF = new javax.swing.JLabel();
        jText_CPF = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_Leitores = new javax.swing.JTable();
        jLabel_Nome = new javax.swing.JLabel();
        jLabel_Leitores_Cadastrados = new javax.swing.JLabel();
        jText_Nome = new javax.swing.JTextField();
        jLabel_Email = new javax.swing.JLabel();
        jButton_Consultar = new javax.swing.JButton();
        jLabel_Endereco = new javax.swing.JLabel();
        jButton_Cadastrar = new javax.swing.JButton();
        jToggle_Validacoes = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gerenciamento de Leitores");

        jButton_Limpar.setText("Limpar Campos");
        jButton_Limpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_LimparActionPerformed(evt);
            }
        });

        jLabel_Telefone.setText("Telefone");

        jButton_Editar.setText("Salvar Edição");
        jButton_Editar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_EditarActionPerformed(evt);
            }
        });

        jLabel_Gerenciamento.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_Gerenciamento.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel_Gerenciamento.setText("Gerenciamento de Leitores");

        jButton_Remover.setText("Remover por CPF");
        jButton_Remover.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_RemoverActionPerformed(evt);
            }
        });

        jLabel_CPF.setText("CPF (Identificador)");

        jTable_Leitores.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {

                },
                new String[] {
                        "CPF", "Nome", "Email", "Telefone", "Endereço"
                }) {
            boolean[] canEdit = new boolean[] {
                    false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable_Leitores);

        jLabel_Nome.setText("Nome Completo");

        jLabel_Leitores_Cadastrados.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_Leitores_Cadastrados.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel_Leitores_Cadastrados.setText("Leitores Cadastrados");

        jLabel_Email.setText("E-mail");

        jButton_Consultar.setText("Consultar por CPF");
        jButton_Consultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_ConsultarActionPerformed(evt);
            }
        });

        jLabel_Endereco.setText("Endereço");

        jButton_Cadastrar.setText("Cadastrar");
        jButton_Cadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_CadastrarActionPerformed(evt);
            }
        });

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
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel_Gerenciamento, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jScrollPane1)
                                        .addComponent(jLabel_Leitores_Cadastrados,
                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(12, 12, 12)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING,
                                                                false)
                                                        .addComponent(jText_Endereco)
                                                        .addComponent(jLabel_Endereco)
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addComponent(jButton_Cadastrar,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 120,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(
                                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(jButton_Consultar)
                                                                .addPreferredGap(
                                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(jButton_Editar,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 125,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(
                                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(jButton_Remover)
                                                                .addPreferredGap(
                                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(jButton_Limpar,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 125,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(
                                                                        javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(jToggle_Validacoes,
                                                                        javax.swing.GroupLayout.DEFAULT_SIZE, 120,
                                                                        Short.MAX_VALUE))
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addGroup(layout.createParallelGroup(
                                                                        javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jText_CPF,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                318,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jLabel_CPF)
                                                                        .addComponent(jText_Telefone,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                318,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jLabel_Telefone))
                                                                .addGap(27, 27, 27)
                                                                .addGroup(layout.createParallelGroup(
                                                                        javax.swing.GroupLayout.Alignment.LEADING,
                                                                        false)
                                                                        .addComponent(jLabel_Email)
                                                                        .addComponent(jLabel_Nome)
                                                                        .addComponent(jText_Nome,
                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                318, Short.MAX_VALUE)
                                                                        .addComponent(jText_Email))))
                                                .addGap(0, 10, Short.MAX_VALUE)))
                                .addContainerGap()));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addComponent(jLabel_Gerenciamento)
                                .addGap(27, 27, 27)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel_CPF)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jText_CPF, javax.swing.GroupLayout.PREFERRED_SIZE, 35,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel_Nome)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jText_Nome, javax.swing.GroupLayout.PREFERRED_SIZE, 35,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel_Endereco)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jText_Endereco, javax.swing.GroupLayout.PREFERRED_SIZE, 35,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel_Telefone)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jText_Telefone, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        35, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel_Email)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jText_Email, javax.swing.GroupLayout.PREFERRED_SIZE, 35,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jButton_Consultar, javax.swing.GroupLayout.PREFERRED_SIZE, 40,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton_Cadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton_Editar, javax.swing.GroupLayout.PREFERRED_SIZE, 40,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton_Remover, javax.swing.GroupLayout.PREFERRED_SIZE, 40,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton_Limpar, javax.swing.GroupLayout.PREFERRED_SIZE, 40,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jToggle_Validacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 40,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(jLabel_Leitores_Cadastrados)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 231, Short.MAX_VALUE)
                                .addContainerGap()));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton_CadastrarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_CadastrarActionPerformed
        String cpf = jText_CPF.getText();
        String nome = jText_Nome.getText();
        String endereco = jText_Endereco.getText();
        String telefone = jText_Telefone.getText();
        String email = jText_Email.getText();

        if (cpf.isEmpty() || nome.isEmpty() || endereco.isEmpty()) {
            JOptionPane.showMessageDialog(this, "CPF, Nome e Endereço são obrigatórios.", "Erro",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (validacoesAtivas) {
            if (!Validador.validarCPF(cpf)) {
                JOptionPane.showMessageDialog(this, "CPF deve conter exatamente 11 dígitos.",
                        "Erro de Validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!Validador.validarTextoObrigatorio(nome)) {
                JOptionPane.showMessageDialog(this, "Nome inválido.", "Erro de Validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!email.isEmpty() && !Validador.validarEmail(email)) {
                JOptionPane.showMessageDialog(this, "Email inválido. Use o formato: exemplo@dominio.com",
                        "Erro de Validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!telefone.isEmpty() && !Validador.validarTelefone(telefone)) {
                JOptionPane.showMessageDialog(this, "Telefone deve conter entre 10 e 11 dígitos.",
                        "Erro de Validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        Leitor novoLeitor = new Leitor(nome, cpf, endereco, telefone, email);
        if (controller.adicionarLeitor(novoLeitor)) {
            JOptionPane.showMessageDialog(this, "Leitor cadastrado com sucesso!");
            limparCampos();
            atualizarTabela();
        } else {
            JOptionPane.showMessageDialog(this, "Já existe um leitor com este CPF.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_jButton_CadastrarActionPerformed

    private void jButton_ConsultarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_ConsultarActionPerformed
        String cpf = jText_CPF.getText();
        if (cpf.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o CPF para consultar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Leitor leitor = controller.consultarLeitor(cpf);
        if (leitor != null) {
            jText_Nome.setText(leitor.getNome());
            jText_Endereco.setText(leitor.getEndereco());
            jText_Telefone.setText(leitor.getTelefone());
            jText_Email.setText(leitor.getEmail());
            jText_CPF.setEditable(false);
        } else {
            JOptionPane.showMessageDialog(this, "Leitor não encontrado.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
        }
    }// GEN-LAST:event_jButton_ConsultarActionPerformed

    private void jButton_EditarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_EditarActionPerformed
        int selectedRow = jTable_Leitores.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um leitor para editar.", "Erro",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String cpf = jText_CPF.getText();
        String nome = jText_Nome.getText();
        String endereco = jText_Endereco.getText();
        String telefone = jText_Telefone.getText();
        String email = jText_Email.getText();

        if (cpf.isEmpty() || nome.isEmpty() || endereco.isEmpty()) {
            JOptionPane.showMessageDialog(this, "CPF, Nome e Endereço são obrigatórios.", "Erro",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (validacoesAtivas) {
            if (!Validador.validarCPF(cpf)) {
                JOptionPane.showMessageDialog(this, "CPF deve conter exatamente 11 dígitos.",
                        "Erro de Validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!Validador.validarTextoObrigatorio(nome)) {
                JOptionPane.showMessageDialog(this, "Nome inválido.", "Erro de Validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!email.isEmpty() && !Validador.validarEmail(email)) {
                JOptionPane.showMessageDialog(this, "Email inválido. Use o formato: exemplo@dominio.com",
                        "Erro de Validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!telefone.isEmpty() && !Validador.validarTelefone(telefone)) {
                JOptionPane.showMessageDialog(this, "Telefone deve conter entre 10 e 11 dígitos.",
                        "Erro de Validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        Leitor leitorEditado = new Leitor(nome, cpf, endereco, telefone, email);

        String cpfOriginal = (String) jTable_Leitores.getValueAt(selectedRow, 0);
        if (controller.atualizarLeitor(cpfOriginal, leitorEditado)) {
            JOptionPane.showMessageDialog(this, "Leitor editado com sucesso!");
            limparCampos();
            atualizarTabela();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao editar leitor.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_jButton_EditarActionPerformed

    private void jButton_RemoverActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_RemoverActionPerformed
        String cpf = jText_CPF.getText();
        if (cpf.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite ou consulte o CPF do leitor a ser removido.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this,
                "Tem certeza que deseja remover o leitor com CPF " + cpf + "?", "Confirmação",
                JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION) {
            if (controller.removerLeitor(cpf)) {
                JOptionPane.showMessageDialog(this, "Leitor removido com sucesso!");
                limparCampos();
                atualizarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Leitor não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_Cadastrar;
    private javax.swing.JButton jButton_Consultar;
    private javax.swing.JButton jButton_Editar;
    private javax.swing.JButton jButton_Limpar;
    private javax.swing.JButton jButton_Remover;
    private javax.swing.JLabel jLabel_CPF;
    private javax.swing.JLabel jLabel_Email;
    private javax.swing.JLabel jLabel_Endereco;
    private javax.swing.JLabel jLabel_Gerenciamento;
    private javax.swing.JLabel jLabel_Leitores_Cadastrados;
    private javax.swing.JLabel jLabel_Nome;
    private javax.swing.JLabel jLabel_Telefone;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable_Leitores;
    private javax.swing.JTextField jText_CPF;
    private javax.swing.JTextField jText_Email;
    private javax.swing.JTextField jText_Endereco;
    private javax.swing.JTextField jText_Nome;
    private javax.swing.JTextField jText_Telefone;
    private javax.swing.JToggleButton jToggle_Validacoes;
    // End of variables declaration//GEN-END:variables
}
