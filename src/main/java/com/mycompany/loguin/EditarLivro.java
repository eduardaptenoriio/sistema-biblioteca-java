
package com.mycompany.loguin;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.UnsupportedLookAndFeelException;

public final class EditarLivro extends javax.swing.JFrame {

    private static final Logger logger = Logger.getLogger(EditarLivro.class.getName());

    public EditarLivro() {
        initComponents();
        id1.setEditable(false);    }
    @SuppressWarnings("unchecked")
   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        id = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        id1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        id2 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setPreferredSize(new java.awt.Dimension(800, 500));
        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(128, 0, 0));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 500));

        jButton1.setBackground(new java.awt.Color(128, 0, 0));
        jButton1.setFont(new java.awt.Font("Nimbus Roman", 0, 15)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Clique aqui para voltar");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jLabel2.setFont(new java.awt.Font("Nimbus Roman", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Sua próxima leitura começa aqui!");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 405, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(16, 16, 16))
        );

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 220, 500);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(600, 500));
        jPanel3.setLayout(null);

        jPanel4.setBackground(new java.awt.Color(128, 0, 0));
        jPanel4.setPreferredSize(new java.awt.Dimension(550, 50));

        jButton2.setBackground(new java.awt.Color(128, 0, 0));
        jButton2.setFont(new java.awt.Font("Nimbus Roman", 0, 15)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Pesquisar\n");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jTextField1.setFont(new java.awt.Font("Nimbus Roman", 0, 15)); // NOI18N
        jTextField1.setForeground(new java.awt.Color(153, 153, 153));
        jTextField1.setText("Busque o ISBN ou Titulo aqui");
        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel4);
        jPanel4.setBounds(10, 10, 550, 40);

        jLabel3.setFont(new java.awt.Font("Nimbus Roman", 0, 16)); // NOI18N
        jLabel3.setText("Quantidade:");
        jPanel3.add(jLabel3);
        jLabel3.setBounds(420, 140, 90, 21);

        jTextField2.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        jTextField2.addActionListener(this::jTextField2ActionPerformed);
        jPanel3.add(jTextField2);
        jTextField2.setBounds(10, 350, 520, 31);

        jLabel4.setFont(new java.awt.Font("Nimbus Roman", 0, 16)); // NOI18N
        jLabel4.setText("Link da Capa:");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(20, 320, 110, 21);

        jTextField3.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        jTextField3.addActionListener(this::jTextField3ActionPerformed);
        jPanel3.add(jTextField3);
        jTextField3.setBounds(20, 170, 280, 31);

        jLabel6.setFont(new java.awt.Font("Nimbus Roman", 0, 16)); // NOI18N
        jLabel6.setText("Editora:");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(80, 210, 70, 21);

        id.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        id.addActionListener(this::idActionPerformed);
        jPanel3.add(id);
        id.setBounds(350, 250, 203, 31);

        jLabel7.setFont(new java.awt.Font("Nimbus Roman", 0, 16)); // NOI18N
        jLabel7.setText("Autor:");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(440, 210, 70, 21);

        jTextField6.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        jTextField6.addActionListener(this::jTextField6ActionPerformed);
        jPanel3.add(jTextField6);
        jTextField6.setBounds(20, 240, 203, 31);

        jButton6.setBackground(new java.awt.Color(128, 0, 0));
        jButton6.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Salvar");
        jButton6.addActionListener(this::jButton6ActionPerformed);
        jPanel3.add(jButton6);
        jButton6.setBounds(100, 400, 140, 30);

        jButton7.setBackground(new java.awt.Color(128, 0, 0));
        jButton7.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Limpar");
        jButton7.addActionListener(this::jButton7ActionPerformed);
        jPanel3.add(jButton7);
        jButton7.setBounds(320, 400, 140, 30);

        jComboBox1.setFont(new java.awt.Font("Nimbus Roman", 0, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Romance", "Fantasia", "Ficção Científica", "Suspense e Policial", "Terror", "Biografia e Autobiografia", "Autoajuda", "Crônica e Ensaio", "Poema e Soneto", "História e Ciências" }));
        jPanel3.add(jComboBox1);
        jComboBox1.setBounds(190, 290, 193, 25);

        id1.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        id1.addActionListener(this::id1ActionPerformed);
        jPanel3.add(id1);
        id1.setBounds(190, 90, 203, 31);

        jLabel5.setFont(new java.awt.Font("Nimbus Roman", 0, 16)); // NOI18N
        jLabel5.setText("Titulo:");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(100, 140, 60, 30);

        id2.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        id2.addActionListener(this::id2ActionPerformed);
        jPanel3.add(id2);
        id2.setBounds(350, 170, 203, 31);

        jPanel1.add(jPanel3);
        jPanel3.setBounds(220, 0, 580, 500);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(85, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
new MenuBibli().setVisible(true);
        this.dispose();
    
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
String busca = jTextField1.getText().trim();
        if (busca.isEmpty() || busca.startsWith("Busque pelo ID")) {
            JOptionPane.showMessageDialog(this, "Digite o ID ou Título do livro para buscar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        LivroDAO dao = new LivroDAO();
        Livro livro = dao.buscarPorIdOuTitulo(busca);

       if (livro != null) {
    id1.setText(String.valueOf(livro.getId()));
    jTextField3.setText(livro.getTitulo());
    id.setText(livro.getAutor());                       // 'id' é o Autor
    id2.setText(String.valueOf(livro.getQuantidade()));  // 'id2' é a Quantidade
    jTextField6.setText(livro.getEditora());
    jComboBox1.setSelectedItem(livro.getCategoria());
    jTextField2.setText(livro.getLinkCapa());

        } else {
            JOptionPane.showMessageDialog(this, "Livro não encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
        
        
        }    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idActionPerformed

    private void jTextField6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField6ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
   String idStr = id1.getText().trim();          // ID
String titulo = jTextField3.getText().trim(); // Título
String autor = id.getText().trim();           // Autor (id)
String qtdStr = id2.getText().trim();         // Quantidade (id2)
String editora = jTextField6.getText().trim();
String categoria = (jComboBox1.getSelectedItem() != null) ? jComboBox1.getSelectedItem().toString() : "";
String linkCapa = jTextField2.getText().trim();

    if (idStr.isEmpty() || titulo.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Busque um livro válido antes de salvar!", "Aviso", JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
        int idLivro = Integer.parseInt(idStr);
        int quantidade = Integer.parseInt(qtdStr);

        // Instanciação utilizando o construtor correto da classe Livro
        Livro livro = new Livro(
            idLivro,
            titulo,
            autor,
            "", // ISBN (passado como string vazia caso não haja campo na tela)
            quantidade,
            editora,
            categoria,
            linkCapa
        );

        LivroDAO dao = new LivroDAO();
        boolean sucesso = dao.atualizar(livro);

        if (sucesso) {
            JOptionPane.showMessageDialog(this, "Livro atualizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar o livro no banco de dados.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "ID e Quantidade devem ser valores numéricos válidos!", "Erro", JOptionPane.ERROR_MESSAGE);
    }

    

    
    
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
      limparCampos();
    }//GEN-LAST:event_jButton7ActionPerformed

    private void id1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_id1ActionPerformed

    private void id2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_id2ActionPerformed

private void limparCampos() {
    id1.setText("");
    id.setText("");
    id2.setText("");
    jTextField1.setText("Busque o ISBN ou Titulo aqui");
    jTextField3.setText("");
    jTextField6.setText("");
    jTextField2.setText("");
    jComboBox1.setSelectedIndex(0);
}

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | UnsupportedLookAndFeelException ex) {
            logger.log(Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new EditarLivro().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField id;
    private javax.swing.JTextField id1;
    private javax.swing.JTextField id2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField6;
    // End of variables declaration//GEN-END:variables
}
