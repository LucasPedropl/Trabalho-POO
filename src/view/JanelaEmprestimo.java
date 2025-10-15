package view;

import controller.ControllerEmprestimo;
import controller.ControllerLeitor;
import controller.ControllerLivro;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Emprestimo;
import controller.Validador;

public class JanelaEmprestimo extends javax.swing.JFrame {

        private final ControllerEmprestimo controller;
        private final DefaultTableModel tableModel;
        private boolean validacoesAtivas = true;

        public JanelaEmprestimo() {
                initComponents();
                // Os controllers de Livro e Leitor são necessários para as validações
                this.controller = new ControllerEmprestimo(new ControllerLivro(), new ControllerLeitor());
                this.tableModel = (DefaultTableModel) jTable_Emprestimos.getModel();
                atualizarTabela();
        }

        private void atualizarTabela() {
                tableModel.setRowCount(0);
                for (Emprestimo emp : controller.getListaEmprestimos()) {
                        tableModel.addRow(new Object[] {
                                        emp.getIdEmprestimo(),
                                        emp.getIdLivroIsbn(),
                                        emp.getIdLeitorCpf(),
                                        emp.getDataEmprestimo(),
                                        emp.getDataDevolucao(),
                                        controller.getStatusEmprestimo(emp) // Coluna de Status
                        });
                }
        }

        private void limparCampos() {
                jText_ISBN.setText("");
                jText_CPF.setText("");
                jText_DataEmprestimo.setText("");
                jText_DataDevolucao.setText("");
        }

        @SuppressWarnings("unchecked")
        // <editor-fold defaultstate="collapsed" desc="Generated
        // Code">//GEN-BEGIN:initComponents
        private void initComponents() {

                jLabel_DataDevolucao = new javax.swing.JLabel();
                jLabel_Gerenciamento = new javax.swing.JLabel();
                jText_DataDevolucao = new javax.swing.JTextField();
                jButton_Registrar_Emprestimo = new javax.swing.JButton();
                jLabel_CPF = new javax.swing.JLabel();
                jText_CPF = new javax.swing.JTextField();
                jScrollPane1 = new javax.swing.JScrollPane();
                jTable_Emprestimos = new javax.swing.JTable();
                jLabel_ISBN = new javax.swing.JLabel();
                jLabel_DataEmprestimo = new javax.swing.JLabel();
                jLabel_Emprestimos_Cadastrados = new javax.swing.JLabel();
                jText_DataEmprestimo = new javax.swing.JTextField();
                jText_ISBN = new javax.swing.JTextField();
                jButton_Registrar_Devolucao = new javax.swing.JButton();
                jButton_Limpar_Campos = new javax.swing.JButton();
                jToggle_Validacoes = new javax.swing.JToggleButton();

                setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
                setTitle("Gerenciamento de Empréstimos");

                jLabel_DataDevolucao.setText("Data de Devolução (dd/mm/aaaa)");

                jLabel_Gerenciamento.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
                jLabel_Gerenciamento.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                jLabel_Gerenciamento.setText("Gerenciamento de Empréstimos");

                jButton_Registrar_Emprestimo.setText("Registrar Empréstimo");
                jButton_Registrar_Emprestimo.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                jButton_Registrar_EmprestimoActionPerformed(evt);
                        }
                });

                jLabel_CPF.setText("CPF do Leitor");

                jTable_Emprestimos.setModel(new javax.swing.table.DefaultTableModel(
                                new Object[][] {

                                },
                                new String[] {
                                                "ID Empréstimo", "ISBN Livro", "CPF Leitor", "Data Empréstimo",
                                                "Data Devolução", "Status"
                                }) {
                        boolean[] canEdit = new boolean[] {
                                        false, false, false, false, false, false
                        };

                        public boolean isCellEditable(int rowIndex, int columnIndex) {
                                return canEdit[columnIndex];
                        }
                });
                jScrollPane1.setViewportView(jTable_Emprestimos);

                jLabel_ISBN.setText("ISBN do Livro");

                jLabel_DataEmprestimo.setText("Data de Empréstimo (dd/mm/aaaa)");

                jLabel_Emprestimos_Cadastrados.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
                jLabel_Emprestimos_Cadastrados.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                jLabel_Emprestimos_Cadastrados.setText("Histórico de Empréstimos");

                jButton_Registrar_Devolucao.setText("Registrar Devolução");
                jButton_Registrar_Devolucao.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                jButton_Registrar_DevolucaoActionPerformed(evt);
                        }
                });

                jButton_Limpar_Campos.setText("Limpar Campos");
                jButton_Limpar_Campos.addActionListener(new java.awt.event.ActionListener() {
                        public void actionPerformed(java.awt.event.ActionEvent evt) {
                                jButton_Limpar_CamposActionPerformed(evt);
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
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                .addComponent(jLabel_Gerenciamento,
                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                Short.MAX_VALUE)
                                                                                .addComponent(jLabel_Emprestimos_Cadastrados,
                                                                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                Short.MAX_VALUE)
                                                                                .addComponent(jScrollPane1)
                                                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                                                                                                layout
                                                                                                                .createSequentialGroup()
                                                                                                                .addGap(0, 20, Short.MAX_VALUE)
                                                                                                                .addGroup(layout
                                                                                                                                .createParallelGroup(
                                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                                                                .addComponent(jButton_Registrar_Emprestimo,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                160,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                                                                .addGap(18, 18, 18)
                                                                                                                                                .addComponent(jButton_Registrar_Devolucao,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                160,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                                                                .addGap(18, 18, 18)
                                                                                                                                                .addComponent(jButton_Limpar_Campos,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                140,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                                                                .addGap(18, 18, 18)
                                                                                                                                                .addComponent(jToggle_Validacoes,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                120,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                                                                .addGroup(layout.createParallelGroup(
                                                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                                                                                                .addComponent(jText_ISBN,
                                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                                378,
                                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                                                                                .addComponent(jLabel_ISBN)
                                                                                                                                                                .addComponent(jText_DataEmprestimo,
                                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                                378,
                                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                                                                                .addComponent(jLabel_DataEmprestimo))
                                                                                                                                                .addGap(18, 18, 18)
                                                                                                                                                .addGroup(layout.createParallelGroup(
                                                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                                                                                                .addComponent(jLabel_DataDevolucao)
                                                                                                                                                                .addComponent(jText_DataDevolucao,
                                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                                378,
                                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                                                                                .addComponent(jLabel_CPF)
                                                                                                                                                                .addComponent(jText_CPF,
                                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                                378,
                                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))))
                                                                                                                .addGap(14, 14, 14)))
                                                                .addContainerGap()));
                layout.setVerticalGroup(
                                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(layout.createSequentialGroup()
                                                                .addGap(24, 24, 24)
                                                                .addComponent(jLabel_Gerenciamento)
                                                                .addGap(28, 28, 28)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.TRAILING)
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addComponent(jLabel_ISBN)
                                                                                                .addPreferredGap(
                                                                                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                                                .addComponent(jText_ISBN,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                35,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addComponent(jLabel_CPF)
                                                                                                .addPreferredGap(
                                                                                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                                                .addComponent(jText_CPF,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                35,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                                .addGap(18, 18, 18)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addComponent(jLabel_DataEmprestimo)
                                                                                                .addPreferredGap(
                                                                                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                                                .addComponent(jText_DataEmprestimo,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                35,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addComponent(jLabel_DataDevolucao)
                                                                                                .addPreferredGap(
                                                                                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                                                .addComponent(jText_DataDevolucao,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                35,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                                .addGap(28, 28, 28)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(jButton_Registrar_Emprestimo,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                40,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addComponent(jButton_Registrar_Devolucao,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                40,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addComponent(jButton_Limpar_Campos,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                40,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addComponent(jToggle_Validacoes,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                40,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                .addGap(27, 27, 27)
                                                                .addComponent(jLabel_Emprestimos_Cadastrados)
                                                                .addPreferredGap(
                                                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(jScrollPane1,
                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                274, Short.MAX_VALUE)
                                                                .addContainerGap()));

                pack();
                setLocationRelativeTo(null);
        }// </editor-fold>//GEN-END:initComponents

        private void jButton_Registrar_EmprestimoActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_Registrar_EmprestimoActionPerformed
                String isbn = jText_ISBN.getText();
                String cpf = jText_CPF.getText();
                String dataEmp = jText_DataEmprestimo.getText();

                if (isbn.isEmpty() || cpf.isEmpty() || dataEmp.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "ISBN, CPF e Data de Empréstimo são obrigatórios.", "Erro",
                                        JOptionPane.ERROR_MESSAGE);
                        return;
                }

                if (validacoesAtivas) {
                        if (!Validador.validarISBN(isbn)) {
                                JOptionPane.showMessageDialog(this, "ISBN inválido. Use o formato: XXX-XX-XXXX-XXX-X",
                                                "Erro de Validação",
                                                JOptionPane.ERROR_MESSAGE);
                                return;
                        }

                        if (!Validador.validarCPF(cpf)) {
                                JOptionPane.showMessageDialog(this, "CPF deve conter exatamente 11 dígitos.",
                                                "Erro de Validação",
                                                JOptionPane.ERROR_MESSAGE);
                                return;
                        }

                        if (!Validador.validarData(dataEmp)) {
                                JOptionPane.showMessageDialog(this,
                                                "Data de empréstimo inválida. Use o formato: dd/mm/aaaa",
                                                "Erro de Validação",
                                                JOptionPane.ERROR_MESSAGE);
                                return;
                        }
                }

                Emprestimo novoEmprestimo = new Emprestimo(isbn, cpf, dataEmp);
                String resultado = controller.registrarEmprestimo(novoEmprestimo);

                if (resultado.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Empréstimo registrado com sucesso!");
                        limparCampos();
                        atualizarTabela();
                } else {
                        JOptionPane.showMessageDialog(this, resultado, "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                }
        }// GEN-LAST:event_jButton_Registrar_EmprestimoActionPerformed

        private void jButton_Registrar_DevolucaoActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_Registrar_DevolucaoActionPerformed
                int selectedRow = jTable_Emprestimos.getSelectedRow();

                if (selectedRow < 0) {
                        JOptionPane.showMessageDialog(this,
                                        "Selecione um empréstimo na tabela para registrar a devolução.",
                                        "Aviso", JOptionPane.WARNING_MESSAGE);
                        return;
                }

                String idEmprestimo = (String) tableModel.getValueAt(selectedRow, 0);
                String dataDev = jText_DataDevolucao.getText();

                if (dataDev.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Informe a data de devolução.", "Erro",
                                        JOptionPane.ERROR_MESSAGE);
                        return;
                }

                if (validacoesAtivas && !Validador.validarData(dataDev)) {
                        JOptionPane.showMessageDialog(this, "Data de devolução inválida. Use o formato: dd/mm/aaaa",
                                        "Erro de Validação",
                                        JOptionPane.ERROR_MESSAGE);
                        return;
                }

                if (controller.registrarDevolucao(idEmprestimo, dataDev)) {
                        JOptionPane.showMessageDialog(this, "Devolução registrada com sucesso!");
                        atualizarTabela();
                } else {
                        JOptionPane.showMessageDialog(this, "Empréstimo não encontrado.", "Erro",
                                        JOptionPane.ERROR_MESSAGE);
                }
        }// GEN-LAST:event_jButton_Registrar_DevolucaoActionPerformed

        private void jButton_Limpar_CamposActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton_Limpar_CamposActionPerformed
                limparCampos();
        }// GEN-LAST:event_jButton_Limpar_CamposActionPerformed

        private void jToggle_ValidacoesActionPerformed(java.awt.event.ActionEvent evt) {
                validacoesAtivas = jToggle_Validacoes.isSelected();
                jToggle_Validacoes.setText(validacoesAtivas ? "Validações ON" : "Validações OFF");
        }

        // Variables declaration - do not modify//GEN-BEGIN:variables
        private javax.swing.JButton jButton_Limpar_Campos;
        private javax.swing.JButton jButton_Registrar_Devolucao;
        private javax.swing.JButton jButton_Registrar_Emprestimo;
        private javax.swing.JLabel jLabel_CPF;
        private javax.swing.JLabel jLabel_DataDevolucao;
        private javax.swing.JLabel jLabel_DataEmprestimo;
        private javax.swing.JLabel jLabel_Emprestimos_Cadastrados;
        private javax.swing.JLabel jLabel_Gerenciamento;
        private javax.swing.JLabel jLabel_ISBN;
        private javax.swing.JScrollPane jScrollPane1;
        private javax.swing.JTable jTable_Emprestimos;
        private javax.swing.JTextField jText_CPF;
        private javax.swing.JTextField jText_DataDevolucao;
        private javax.swing.JTextField jText_DataEmprestimo;
        private javax.swing.JTextField jText_ISBN;
        private javax.swing.JToggleButton jToggle_Validacoes;
        // End of variables declaration//GEN-END:variables
}
