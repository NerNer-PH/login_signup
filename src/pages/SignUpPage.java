
package pages;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;
import javax.swing.JOptionPane;


public class SignUpPage extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SignUpPage.class.getName());

  
    public SignUpPage() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        Lefty = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        txtEmailAddress = new javax.swing.JTextField();
        jPanel8 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        jPanel14 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        jPanel9 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        txtConfirmPassword = new javax.swing.JPasswordField();
        jPanel10 = new javax.swing.JPanel();
        checkBox = new javax.swing.JCheckBox();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jPanel13 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        Righty = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();

        jLabel2.setText("jLabel2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(new java.awt.Dimension(1000, 570));

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane2.setAlignmentX(0.0F);
        jScrollPane2.setAlignmentY(0.0F);
        jScrollPane2.setPreferredSize(new java.awt.Dimension(1000, 570));

        jPanel2.setLayout(new java.awt.BorderLayout());

        Lefty.setBackground(new java.awt.Color(255, 255, 255));
        Lefty.setPreferredSize(new java.awt.Dimension(500, 715));
        Lefty.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 0));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(500, 70));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 70, Short.MAX_VALUE)
        );

        Lefty.add(jPanel4);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(500, 105));
        jPanel3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 0));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setPreferredSize(new java.awt.Dimension(500, 50));
        jPanel5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 0));

        jLabel1.setFont(new java.awt.Font("Agency FB", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("SIGN-UP!");
        jPanel5.add(jLabel1);

        jPanel3.add(jPanel5);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setPreferredSize(new java.awt.Dimension(500, 20));
        jPanel6.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 0));

        jLabel5.setFont(new java.awt.Font("Agency FB", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText(" Welcome! Please enter your sign-up details.");
        jPanel6.add(jLabel5);

        jPanel3.add(jPanel6);

        Lefty.add(jPanel3);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setPreferredSize(new java.awt.Dimension(500, 360));
        jPanel7.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 15));

        jPanel15.setOpaque(false);
        jPanel15.setPreferredSize(new java.awt.Dimension(325, 60));
        jPanel15.setLayout(new java.awt.BorderLayout());

        jLabel8.setFont(new java.awt.Font("Agency FB", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-email-24.png"))); // NOI18N
        jLabel8.setText("Email Address");
        jPanel15.add(jLabel8, java.awt.BorderLayout.CENTER);

        txtEmailAddress.setBackground(new java.awt.Color(204, 204, 204));
        txtEmailAddress.setForeground(new java.awt.Color(0, 0, 0));
        txtEmailAddress.setPreferredSize(new java.awt.Dimension(74, 35));
        jPanel15.add(txtEmailAddress, java.awt.BorderLayout.PAGE_END);

        jPanel7.add(jPanel15);

        jPanel8.setOpaque(false);
        jPanel8.setPreferredSize(new java.awt.Dimension(325, 60));
        jPanel8.setLayout(new java.awt.BorderLayout());

        jLabel3.setFont(new java.awt.Font("Agency FB", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-username-24.png"))); // NOI18N
        jLabel3.setText("Username");
        jPanel8.add(jLabel3, java.awt.BorderLayout.CENTER);

        txtUsername.setBackground(new java.awt.Color(204, 204, 204));
        txtUsername.setForeground(new java.awt.Color(0, 0, 0));
        txtUsername.setPreferredSize(new java.awt.Dimension(74, 35));
        jPanel8.add(txtUsername, java.awt.BorderLayout.PAGE_END);

        jPanel7.add(jPanel8);

        jPanel14.setOpaque(false);
        jPanel14.setPreferredSize(new java.awt.Dimension(325, 60));
        jPanel14.setLayout(new java.awt.BorderLayout());

        jLabel7.setFont(new java.awt.Font("Agency FB", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-password2020-24.png"))); // NOI18N
        jLabel7.setText("Password");
        jPanel14.add(jLabel7, java.awt.BorderLayout.CENTER);

        txtPassword.setBackground(new java.awt.Color(204, 204, 204));
        txtPassword.setForeground(new java.awt.Color(0, 0, 0));
        txtPassword.setPreferredSize(new java.awt.Dimension(94, 35));
        jPanel14.add(txtPassword, java.awt.BorderLayout.PAGE_END);

        jPanel7.add(jPanel14);

        jPanel9.setOpaque(false);
        jPanel9.setPreferredSize(new java.awt.Dimension(325, 60));
        jPanel9.setLayout(new java.awt.BorderLayout());

        jLabel4.setFont(new java.awt.Font("Agency FB", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-show-password-24.png"))); // NOI18N
        jLabel4.setText("Confirm Password");
        jPanel9.add(jLabel4, java.awt.BorderLayout.CENTER);

        txtConfirmPassword.setBackground(new java.awt.Color(204, 204, 204));
        txtConfirmPassword.setForeground(new java.awt.Color(0, 0, 0));
        txtConfirmPassword.setPreferredSize(new java.awt.Dimension(94, 35));
        jPanel9.add(txtConfirmPassword, java.awt.BorderLayout.PAGE_END);

        jPanel7.add(jPanel9);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setPreferredSize(new java.awt.Dimension(325, 50));
        jPanel10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 0, 0));

        checkBox.setBackground(new java.awt.Color(255, 255, 255));
        checkBox.setFont(new java.awt.Font("Agency FB", 0, 18)); // NOI18N
        checkBox.setForeground(new java.awt.Color(102, 102, 102));
        checkBox.setText("Show password");
        checkBox.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        checkBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkBoxActionPerformed(evt);
            }
        });
        jPanel10.add(checkBox);

        jPanel7.add(jPanel10);

        Lefty.add(jPanel7);

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setPreferredSize(new java.awt.Dimension(500, 75));

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setPreferredSize(new java.awt.Dimension(325, 100));
        jPanel12.setLayout(new java.awt.BorderLayout());

        jButton1.setBackground(new java.awt.Color(234, 69, 76));
        jButton1.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-login-24.png"))); // NOI18N
        jButton1.setText("SIGN-UP");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.setPreferredSize(new java.awt.Dimension(79, 40));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel12.add(jButton1, java.awt.BorderLayout.PAGE_START);

        jPanel11.add(jPanel12);

        Lefty.add(jPanel11);

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setPreferredSize(new java.awt.Dimension(500, 50));
        jPanel13.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 3, 5));

        jLabel6.setFont(new java.awt.Font("Agency FB", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Already have an account?");
        jPanel13.add(jLabel6);

        jButton2.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(0, 0, 0));
        jButton2.setText("Login");
        jButton2.setAlignmentY(0.0F);
        jButton2.setBorder(null);
        jButton2.setContentAreaFilled(false);
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel13.add(jButton2);

        Lefty.add(jPanel13);

        jPanel2.add(Lefty, java.awt.BorderLayout.CENTER);

        Righty.setBackground(new java.awt.Color(0, 0, 255));
        Righty.setPreferredSize(new java.awt.Dimension(500, 715));
        Righty.setRequestFocusEnabled(false);
        Righty.setLayout(new java.awt.BorderLayout());

        jLabel9.setIcon(new javax.swing.ImageIcon("C:\\Users\\Lenovo\\Documents\\JANJAN\\PROGRAMMING\\Healthy_Hustle\\src\\backGround\\sign-UpFinal.png")); // NOI18N
        Righty.add(jLabel9, java.awt.BorderLayout.CENTER);

        jPanel2.add(Righty, java.awt.BorderLayout.EAST);

        jScrollPane2.setViewportView(jPanel2);

        getContentPane().add(jScrollPane2, java.awt.BorderLayout.CENTER);

        setSize(new java.awt.Dimension(1000, 600));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void checkBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkBoxActionPerformed
        if (checkBox.isSelected()) {
            txtPassword.setEchoChar((char)0);
            txtConfirmPassword.setEchoChar((char)0);
        }
        else {
            txtPassword.setEchoChar('*');
            txtConfirmPassword.setEchoChar('*');
        }
    }//GEN-LAST:event_checkBoxActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        
        LoginPage loginPage = new LoginPage();
        loginPage.setVisible(true);
        this.dispose();
    
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        
        String emailAddress = txtEmailAddress.getText();
        String username = txtUsername.getText();
        String password = txtPassword.getText();
        String confirmPassword = txtConfirmPassword.getText();
        
        //key para Encryption
        int key = 6;
        
        if (emailAddress.isEmpty() || username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            
            JOptionPane.showMessageDialog(null, "Fill all Text in Fields!", "Put Text", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            
            JOptionPane.showMessageDialog(null, "Password & Confirm password do not match!", "Match!", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!emailAddress.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            
            JOptionPane.showMessageDialog(null, "Invalid Email Address!", "Invalid!", JOptionPane.WARNING_MESSAGE);
            return;
            
        }
        
        if (!username.matches("^[A-Z0-9].*")) {
            
            JOptionPane.showMessageDialog(null, "Username must start with UPPERCASE!", "Invalid Username!", JOptionPane.WARNING_MESSAGE);
            return;
            
        }
        
        if (password.length() < 6 || password.length() > 16) {
            
            JOptionPane.showMessageDialog(null, "Password must be 6-16 characters!", "Invalid Password!", JOptionPane.WARNING_MESSAGE);
            return;
            
        }
        
        
        
        try {
            
            boolean found = false;
            
            // read if nag exist na ang email ug username
            try (Scanner reader = new Scanner(new File("D:\\Lenovo\\Documents\\JANJAN\\DATABASE\\database.txt"))) {
                
                while (reader.hasNextLine()) {
                    
                    String line = reader.nextLine();
                    String[] data = line.split(",");
                    
                    if (data.length < 3) {
                        continue;
                    }
                    
                    String email = data[0];
                    String userN = data[1];
                    
                    if (emailAddress.equals(email)) {
                        found = true;
                        JOptionPane.showMessageDialog(null, "Email is Already Used!", "Already Used!", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    if (username.equals(userN)) {
                        found = true;
                        JOptionPane.showMessageDialog(null, "Username is Already Used!", "Already Used!", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                }
            } catch (Exception e) {
                
                e.printStackTrace(); 
                JOptionPane.showMessageDialog(null, "Error occurred!","", JOptionPane.ERROR_MESSAGE);
                
            }
            
            String encryptedMsg = encryptPassword(password, key);
        
            FileWriter writer = new FileWriter("D:\\Lenovo\\Documents\\JANJAN\\DATABASE\\database.txt", true);
            writer.write(emailAddress + "," + username + "," + encryptedMsg);
            writer.write(System.lineSeparator());
            writer.close();
            
            JOptionPane.showMessageDialog(null, "Successfully Registered!", "Sign Up", JOptionPane.INFORMATION_MESSAGE);
            
            LoginPage loginP = new LoginPage();
            loginP.setVisible(true);
            this.dispose();
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            
        }
    }//GEN-LAST:event_jButton1ActionPerformed
    
    public static String encryptPassword (String msg, int key) {
        
        StringBuilder encrypted = new StringBuilder();
        
        for (int i = 0; i < msg.length(); i++) {
            
            char ch = msg.charAt(i);
            encrypted.append((char)(ch + key));
           
        }
        
        return encrypted.toString();
        
    }
   
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new LoginPage().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Lefty;
    private javax.swing.JPanel Righty;
    private javax.swing.JCheckBox checkBox;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPasswordField txtConfirmPassword;
    private javax.swing.JTextField txtEmailAddress;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
