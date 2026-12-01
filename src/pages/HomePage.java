package pages;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.time.format.DateTimeFormatter;


public class HomePage extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HomePage.class.getName());
    
    
    //declare variable diri
    
    String selectedWorkoutType = "";
    DefaultTableModel model;
    String currentUser;
    
    
    
    public HomePage(String username) {
        initComponents();
        
        this.currentUser = username;
        
        lblUsername.setText(username);
        
        model = (DefaultTableModel) workoutTable.getModel();
         
         loadWorkoutData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel38 = new javax.swing.JPanel();
        jPanel37 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        homeBG = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jPanel11 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jPanel14 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jButton5 = new javax.swing.JButton();
        parentPanel = new javax.swing.JPanel();
        homePagePanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        jButton6 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        plannerPagePanel = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        txtWorkoutTitle = new javax.swing.JTextField();
        jPanel23 = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        jPanel22 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        jButton10 = new javax.swing.JButton();
        jPanel26 = new javax.swing.JPanel();
        jButton11 = new javax.swing.JButton();
        jPanel46 = new javax.swing.JPanel();
        jPanel45 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        txtWorkoutDate = new javax.swing.JTextField();
        jPanel47 = new javax.swing.JPanel();
        jPanel28 = new javax.swing.JPanel();
        jButton7 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        habitPagePanel = new javax.swing.JPanel();
        jPanel29 = new javax.swing.JPanel();
        jPanel30 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jPanel31 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        workoutTable = new javax.swing.JTable();
        jPanel32 = new javax.swing.JPanel();
        jPanel33 = new javax.swing.JPanel();
        jButton13 = new javax.swing.JButton();
        jPanel34 = new javax.swing.JPanel();
        jButton9 = new javax.swing.JButton();
        jPanel35 = new javax.swing.JPanel();
        jButton12 = new javax.swing.JButton();
        jPanel36 = new javax.swing.JPanel();
        jButton8 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        accountPagePanel = new javax.swing.JPanel();
        jPanel39 = new javax.swing.JPanel();
        jPanel40 = new javax.swing.JPanel();
        jPanel41 = new javax.swing.JPanel();
        jPanel42 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jPanel43 = new javax.swing.JPanel();
        lblUsername = new javax.swing.JLabel();
        jPanel44 = new javax.swing.JPanel();
        jButton4 = new javax.swing.JButton();
        jLabel17 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(1080, 80));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel4.setBackground(new java.awt.Color(234, 69, 76));
        jPanel4.setPreferredSize(new java.awt.Dimension(800, 80));
        jPanel4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));

        jPanel6.setBackground(new java.awt.Color(153, 153, 255));
        jPanel6.setOpaque(false);
        jPanel6.setPreferredSize(new java.awt.Dimension(150, 100));
        jPanel6.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 2));

        jPanel38.setMinimumSize(new java.awt.Dimension(20, 20));
        jPanel38.setOpaque(false);
        jPanel38.setPreferredSize(new java.awt.Dimension(50, 100));

        javax.swing.GroupLayout jPanel38Layout = new javax.swing.GroupLayout(jPanel38);
        jPanel38.setLayout(jPanel38Layout);
        jPanel38Layout.setHorizontalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        jPanel38Layout.setVerticalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jPanel6.add(jPanel38);

        jPanel37.setOpaque(false);
        jPanel37.setPreferredSize(new java.awt.Dimension(75, 100));
        jPanel37.add(jLabel5);

        jPanel6.add(jPanel37);

        jPanel4.add(jPanel6);

        jPanel15.setOpaque(false);
        jPanel15.setPreferredSize(new java.awt.Dimension(200, 100));

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 200, Short.MAX_VALUE)
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jPanel4.add(jPanel15);

        homeBG.setBackground(new java.awt.Color(51, 102, 255));
        homeBG.setOpaque(false);
        homeBG.setPreferredSize(new java.awt.Dimension(120, 100));
        homeBG.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 24));

        jButton1.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(0, 0, 0));
        jButton1.setText("HOME");
        jButton1.setContentAreaFilled(false);
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        homeBG.add(jButton1);

        jPanel4.add(homeBG);

        jPanel11.setBackground(new java.awt.Color(51, 102, 255));
        jPanel11.setOpaque(false);
        jPanel11.setPreferredSize(new java.awt.Dimension(120, 100));
        jPanel11.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 24));

        jButton2.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(0, 0, 0));
        jButton2.setText("PLANNER");
        jButton2.setContentAreaFilled(false);
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel11.add(jButton2);

        jPanel4.add(jPanel11);

        jPanel14.setBackground(new java.awt.Color(51, 102, 255));
        jPanel14.setOpaque(false);
        jPanel14.setPreferredSize(new java.awt.Dimension(120, 100));
        jPanel14.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 24));

        jButton3.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(0, 0, 0));
        jButton3.setText("PROGRESS");
        jButton3.setContentAreaFilled(false);
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel14.add(jButton3);

        jPanel4.add(jPanel14);

        jPanel2.add(jPanel4, java.awt.BorderLayout.WEST);

        jPanel5.setBackground(new java.awt.Color(234, 69, 76));
        jPanel5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 0));

        jPanel7.setOpaque(false);

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jPanel5.add(jPanel7);

        jPanel13.setBackground(new java.awt.Color(204, 204, 255));
        jPanel13.setOpaque(false);
        jPanel13.setPreferredSize(new java.awt.Dimension(80, 100));
        jPanel13.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 14));

        jButton5.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(0, 0, 0));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-account-40.png"))); // NOI18N
        jButton5.setContentAreaFilled(false);
        jButton5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel13.add(jButton5);

        jPanel5.add(jPanel13);

        jPanel2.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel2, java.awt.BorderLayout.NORTH);

        parentPanel.setBackground(new java.awt.Color(0, 102, 0));
        parentPanel.setLayout(new java.awt.CardLayout());

        homePagePanel.setBackground(new java.awt.Color(255, 255, 255));
        homePagePanel.setLayout(null);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setOpaque(false);
        jPanel3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 0));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setOpaque(false);
        jPanel8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 0));

        jLabel8.setFont(new java.awt.Font("Agency FB", 1, 48)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("START YOUR");
        jPanel8.add(jLabel8);

        jPanel3.add(jPanel8);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setOpaque(false);
        jPanel9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 0));

        jLabel9.setFont(new java.awt.Font("Agency FB", 1, 48)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("FITNESS JOURNEY");
        jPanel9.add(jLabel9);

        jPanel3.add(jPanel9);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setOpaque(false);
        jPanel10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 0));

        jLabel10.setFont(new java.awt.Font("Agency FB", 1, 48)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("NOW!");
        jPanel10.add(jLabel10);

        jPanel3.add(jPanel10);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setOpaque(false);
        jPanel12.setPreferredSize(new java.awt.Dimension(360, 50));
        jPanel12.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 0));

        jLabel11.setFont(new java.awt.Font("Agency FB", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Plan and learn for your fitness journey");
        jPanel12.add(jLabel11);

        jPanel3.add(jPanel12);

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));
        jPanel16.setOpaque(false);
        jPanel16.setPreferredSize(new java.awt.Dimension(360, 50));
        jPanel16.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 0));

        jButton6.setBackground(new java.awt.Color(234, 69, 76));
        jButton6.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("START");
        jButton6.setPreferredSize(new java.awt.Dimension(90, 40));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel16.add(jButton6);

        jPanel3.add(jPanel16);

        homePagePanel.add(jPanel3);
        jPanel3.setBounds(70, 110, 390, 420);

        jLabel1.setIcon(new javax.swing.ImageIcon("D:\\Lenovo\\Documents\\JANJAN\\PROGRAMMING\\Healthy_Hustle\\src\\backGround\\homefinal2.png")); // NOI18N
        homePagePanel.add(jLabel1);
        jLabel1.setBounds(0, 0, 1070, 520);

        parentPanel.add(homePagePanel, "card2");

        plannerPagePanel.setBackground(new java.awt.Color(255, 153, 153));
        plannerPagePanel.setLayout(null);

        jPanel17.setOpaque(false);
        jPanel17.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 45));

        jPanel18.setBackground(new java.awt.Color(255, 255, 255));
        jPanel18.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel18.setPreferredSize(new java.awt.Dimension(500, 400));
        jPanel18.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 0));

        jPanel20.setOpaque(false);
        jPanel20.setPreferredSize(new java.awt.Dimension(400, 100));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-dumbbell-100.png"))); // NOI18N
        jPanel20.add(jLabel4);

        jPanel18.add(jPanel20);

        jPanel19.setBackground(new java.awt.Color(255, 255, 255));
        jPanel19.setMinimumSize(new java.awt.Dimension(500, 100));
        jPanel19.setPreferredSize(new java.awt.Dimension(400, 60));
        jPanel19.setLayout(new java.awt.BorderLayout());

        jLabel6.setFont(new java.awt.Font("Agency FB", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Workout Title");
        jPanel19.add(jLabel6, java.awt.BorderLayout.CENTER);

        txtWorkoutTitle.setBackground(new java.awt.Color(204, 204, 204));
        txtWorkoutTitle.setForeground(new java.awt.Color(0, 0, 0));
        txtWorkoutTitle.setPreferredSize(new java.awt.Dimension(74, 30));
        jPanel19.add(txtWorkoutTitle, java.awt.BorderLayout.PAGE_END);

        jPanel18.add(jPanel19);

        jPanel23.setOpaque(false);
        jPanel23.setPreferredSize(new java.awt.Dimension(400, 5));

        javax.swing.GroupLayout jPanel23Layout = new javax.swing.GroupLayout(jPanel23);
        jPanel23.setLayout(jPanel23Layout);
        jPanel23Layout.setHorizontalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jPanel23Layout.setVerticalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );

        jPanel18.add(jPanel23);

        jPanel21.setMinimumSize(new java.awt.Dimension(500, 100));
        jPanel21.setOpaque(false);
        jPanel21.setPreferredSize(new java.awt.Dimension(400, 60));
        jPanel21.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));

        jPanel22.setOpaque(false);
        jPanel22.setPreferredSize(new java.awt.Dimension(400, 22));
        jPanel22.setLayout(new java.awt.BorderLayout());

        jLabel12.setFont(new java.awt.Font("Agency FB", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Workout Type");
        jPanel22.add(jLabel12, java.awt.BorderLayout.NORTH);

        jPanel21.add(jPanel22);

        jPanel25.setOpaque(false);
        jPanel25.setPreferredSize(new java.awt.Dimension(120, 100));
        jPanel25.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 5));

        jButton10.setBackground(new java.awt.Color(204, 204, 204));
        jButton10.setFont(new java.awt.Font("Agency FB", 0, 14)); // NOI18N
        jButton10.setForeground(new java.awt.Color(0, 0, 0));
        jButton10.setText("GYM");
        jButton10.setPreferredSize(new java.awt.Dimension(90, 28));
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        jPanel25.add(jButton10);

        jPanel21.add(jPanel25);

        jPanel26.setOpaque(false);
        jPanel26.setPreferredSize(new java.awt.Dimension(120, 100));
        jPanel26.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 5));

        jButton11.setBackground(new java.awt.Color(204, 204, 204));
        jButton11.setFont(new java.awt.Font("Agency FB", 0, 14)); // NOI18N
        jButton11.setForeground(new java.awt.Color(0, 0, 0));
        jButton11.setText("HOME");
        jButton11.setPreferredSize(new java.awt.Dimension(90, 28));
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        jPanel26.add(jButton11);

        jPanel21.add(jPanel26);

        jPanel18.add(jPanel21);

        jPanel46.setOpaque(false);
        jPanel46.setPreferredSize(new java.awt.Dimension(400, 5));

        javax.swing.GroupLayout jPanel46Layout = new javax.swing.GroupLayout(jPanel46);
        jPanel46.setLayout(jPanel46Layout);
        jPanel46Layout.setHorizontalGroup(
            jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jPanel46Layout.setVerticalGroup(
            jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );

        jPanel18.add(jPanel46);

        jPanel45.setBackground(new java.awt.Color(255, 255, 255));
        jPanel45.setMinimumSize(new java.awt.Dimension(500, 100));
        jPanel45.setPreferredSize(new java.awt.Dimension(400, 60));
        jPanel45.setLayout(new java.awt.BorderLayout());

        jLabel14.setFont(new java.awt.Font("Agency FB", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(0, 0, 0));
        jLabel14.setText("Date to Start");
        jPanel45.add(jLabel14, java.awt.BorderLayout.CENTER);

        txtWorkoutDate.setBackground(new java.awt.Color(204, 204, 204));
        txtWorkoutDate.setForeground(new java.awt.Color(0, 0, 0));
        txtWorkoutDate.setPreferredSize(new java.awt.Dimension(74, 30));
        jPanel45.add(txtWorkoutDate, java.awt.BorderLayout.PAGE_END);

        jPanel18.add(jPanel45);

        jPanel47.setOpaque(false);
        jPanel47.setPreferredSize(new java.awt.Dimension(400, 20));

        javax.swing.GroupLayout jPanel47Layout = new javax.swing.GroupLayout(jPanel47);
        jPanel47.setLayout(jPanel47Layout);
        jPanel47Layout.setHorizontalGroup(
            jPanel47Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jPanel47Layout.setVerticalGroup(
            jPanel47Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 20, Short.MAX_VALUE)
        );

        jPanel18.add(jPanel47);

        jPanel28.setOpaque(false);
        jPanel28.setPreferredSize(new java.awt.Dimension(400, 50));
        jPanel28.setLayout(new java.awt.BorderLayout());

        jButton7.setBackground(new java.awt.Color(234, 69, 76));
        jButton7.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("ADD TO PLAN");
        jButton7.setPreferredSize(new java.awt.Dimension(79, 40));
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel28.add(jButton7, java.awt.BorderLayout.NORTH);

        jPanel18.add(jPanel28);

        jPanel17.add(jPanel18);

        plannerPagePanel.add(jPanel17);
        jPanel17.setBounds(0, 0, 1070, 510);

        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        plannerPagePanel.add(jLabel2);
        jLabel2.setBounds(0, 0, 1070, 0);

        parentPanel.add(plannerPagePanel, "card3");

        habitPagePanel.setBackground(new java.awt.Color(255, 255, 153));
        habitPagePanel.setForeground(new java.awt.Color(0, 0, 0));
        habitPagePanel.setLayout(null);

        jPanel29.setBackground(new java.awt.Color(255, 255, 255));
        jPanel29.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel29.setPreferredSize(new java.awt.Dimension(500, 400));
        jPanel29.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 0));

        jPanel30.setOpaque(false);
        jPanel30.setPreferredSize(new java.awt.Dimension(450, 100));
        jPanel30.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 30));

        jLabel13.setFont(new java.awt.Font("Agency FB", 1, 36)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-list-view-50.png"))); // NOI18N
        jLabel13.setText("WORKOUT PROGRESS");
        jPanel30.add(jLabel13);

        jPanel29.add(jPanel30);

        jPanel31.setBackground(new java.awt.Color(255, 255, 255));
        jPanel31.setPreferredSize(new java.awt.Dimension(450, 200));
        jPanel31.setLayout(new java.awt.BorderLayout());

        workoutTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Workout Title", "Workout Type", "Date to Start", "Progress"
            }
        ));
        jScrollPane1.setViewportView(workoutTable);

        jPanel31.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel29.add(jPanel31);

        jPanel32.setOpaque(false);
        jPanel32.setPreferredSize(new java.awt.Dimension(450, 100));
        jPanel32.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 12, 10));

        jPanel33.setOpaque(false);
        jPanel33.setPreferredSize(new java.awt.Dimension(100, 50));
        jPanel33.setLayout(new java.awt.BorderLayout());

        jButton13.setBackground(new java.awt.Color(51, 153, 0));
        jButton13.setFont(new java.awt.Font("Agency FB", 1, 14)); // NOI18N
        jButton13.setForeground(new java.awt.Color(255, 255, 255));
        jButton13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-complete-15.png"))); // NOI18N
        jButton13.setText("COMPLETE");
        jButton13.setPreferredSize(new java.awt.Dimension(90, 40));
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });
        jPanel33.add(jButton13, java.awt.BorderLayout.NORTH);

        jPanel32.add(jPanel33);

        jPanel34.setOpaque(false);
        jPanel34.setPreferredSize(new java.awt.Dimension(100, 50));
        jPanel34.setLayout(new java.awt.BorderLayout());

        jButton9.setBackground(new java.awt.Color(0, 51, 204));
        jButton9.setFont(new java.awt.Font("Agency FB", 1, 14)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-edit-pencil-15.png"))); // NOI18N
        jButton9.setText("EDIT");
        jButton9.setPreferredSize(new java.awt.Dimension(90, 40));
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        jPanel34.add(jButton9, java.awt.BorderLayout.NORTH);

        jPanel32.add(jPanel34);

        jPanel35.setOpaque(false);
        jPanel35.setPreferredSize(new java.awt.Dimension(100, 50));
        jPanel35.setLayout(new java.awt.BorderLayout());

        jButton12.setBackground(new java.awt.Color(195, 45, 52));
        jButton12.setFont(new java.awt.Font("Agency FB", 1, 14)); // NOI18N
        jButton12.setForeground(new java.awt.Color(255, 255, 255));
        jButton12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-trash-14.png"))); // NOI18N
        jButton12.setText("REMOVE");
        jButton12.setPreferredSize(new java.awt.Dimension(90, 40));
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        jPanel35.add(jButton12, java.awt.BorderLayout.NORTH);

        jPanel32.add(jPanel35);

        jPanel36.setOpaque(false);
        jPanel36.setPreferredSize(new java.awt.Dimension(100, 50));
        jPanel36.setLayout(new java.awt.BorderLayout());

        jButton8.setBackground(new java.awt.Color(153, 153, 153));
        jButton8.setFont(new java.awt.Font("Agency FB", 1, 14)); // NOI18N
        jButton8.setForeground(new java.awt.Color(0, 0, 0));
        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-plus-15 (1).png"))); // NOI18N
        jButton8.setText("ADD");
        jButton8.setPreferredSize(new java.awt.Dimension(90, 40));
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel36.add(jButton8, java.awt.BorderLayout.NORTH);

        jPanel32.add(jPanel36);

        jPanel29.add(jPanel32);

        habitPagePanel.add(jPanel29);
        jPanel29.setBounds(285, 45, 500, 400);

        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        habitPagePanel.add(jLabel3);
        jLabel3.setBounds(0, 0, 0, 0);

        parentPanel.add(habitPagePanel, "card3");

        accountPagePanel.setBackground(new java.awt.Color(153, 255, 204));
        accountPagePanel.setForeground(new java.awt.Color(0, 0, 0));
        accountPagePanel.setLayout(null);

        jPanel39.setOpaque(false);
        jPanel39.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 45));

        jPanel40.setBackground(new java.awt.Color(255, 255, 255));
        jPanel40.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel40.setPreferredSize(new java.awt.Dimension(500, 400));
        jPanel40.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 0, 0));

        jPanel41.setOpaque(false);
        jPanel41.setPreferredSize(new java.awt.Dimension(450, 100));

        javax.swing.GroupLayout jPanel41Layout = new javax.swing.GroupLayout(jPanel41);
        jPanel41.setLayout(jPanel41Layout);
        jPanel41Layout.setHorizontalGroup(
            jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel41Layout.setVerticalGroup(
            jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jPanel40.add(jPanel41);

        jPanel42.setOpaque(false);
        jPanel42.setPreferredSize(new java.awt.Dimension(450, 100));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8-account-100.png"))); // NOI18N
        jPanel42.add(jLabel7);

        jPanel40.add(jPanel42);

        jPanel43.setOpaque(false);
        jPanel43.setPreferredSize(new java.awt.Dimension(450, 60));

        lblUsername.setFont(new java.awt.Font("Agency FB", 1, 24)); // NOI18N
        lblUsername.setForeground(new java.awt.Color(0, 0, 0));
        lblUsername.setText("Username");
        jPanel43.add(lblUsername);

        jPanel40.add(jPanel43);

        jPanel44.setMinimumSize(new java.awt.Dimension(450, 100));
        jPanel44.setOpaque(false);
        jPanel44.setPreferredSize(new java.awt.Dimension(450, 50));

        jButton4.setBackground(new java.awt.Color(234, 69, 76));
        jButton4.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        jButton4.setText("LOGOUT");
        jButton4.setPreferredSize(new java.awt.Dimension(100, 40));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel44.add(jButton4);

        jPanel40.add(jPanel44);

        jPanel39.add(jPanel40);

        accountPagePanel.add(jPanel39);
        jPanel39.setBounds(0, 0, 1070, 510);

        jLabel17.setForeground(new java.awt.Color(0, 0, 0));
        accountPagePanel.add(jLabel17);
        jLabel17.setBounds(0, 0, 1070, 0);

        parentPanel.add(accountPagePanel, "card3");

        jPanel1.add(parentPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        setSize(new java.awt.Dimension(1080, 600));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        parentPanel.removeAll();
        parentPanel.add(habitPagePanel);
        parentPanel.repaint();
        parentPanel.revalidate();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        
        parentPanel.removeAll();
        parentPanel.add(homePagePanel);
        parentPanel.repaint();
        parentPanel.revalidate();
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

        parentPanel.removeAll();
        parentPanel.add(plannerPagePanel);
        parentPanel.repaint();
        parentPanel.revalidate();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        parentPanel.removeAll();
        parentPanel.add(accountPagePanel);
        parentPanel.repaint();
        parentPanel.revalidate();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        parentPanel.removeAll();
        parentPanel.add(plannerPagePanel);
        parentPanel.repaint();
        parentPanel.revalidate();
    }//GEN-LAST:event_jButton6ActionPerformed
    
    //add to butn code
    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        
        //declare variables
        String workoutTitle = txtWorkoutTitle.getText();
        String date = txtWorkoutDate.getText();
        
        //Format sa Date
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        
        
        //restrictions kung empty and fields
        if (workoutTitle.isEmpty() && selectedWorkoutType.isEmpty() && date.isEmpty()){
            
            JOptionPane.showMessageDialog(null, "Please complete all fields!");
            return;
        }
         if (workoutTitle.isEmpty()) {
            
            JOptionPane.showMessageDialog(null, "Please Put Workout Title!");
            return;
        }
          if (selectedWorkoutType.isEmpty()) {
            
            JOptionPane.showMessageDialog(null, "Please Select Workout Type");
            return;
        }
          if (date.isEmpty()) {
            
            JOptionPane.showMessageDialog(null, "Please Put Date");
            return;
        }
          
          

    try {

        
        LocalDate selectedDate = LocalDate.parse(date, formatter);

        
        if (selectedDate.isBefore(LocalDate.now())) {JOptionPane.showMessageDialog(null,"Please choose today or a future date!");
            return;
        }

    } catch (DateTimeParseException e) {

        JOptionPane.showMessageDialog(null,"Invalid Date Format!\nUse: yyyy-MM-dd\nExample: 2026-05-20");
        return;
    }
          
        
        
        String progress = "Pending";
        
        model.addRow(new Object[]{workoutTitle,selectedWorkoutType,date, progress});
        //method(parameter)
        saveWorkout(workoutTitle,selectedWorkoutType,date,progress);

        JOptionPane.showMessageDialog(null,"Workout Added Successfully!");

        
        clearFields();
        
        parentPanel.removeAll();
        parentPanel.add(habitPagePanel);
        parentPanel.repaint();
        parentPanel.revalidate();
    }//GEN-LAST:event_jButton7ActionPerformed
    //GYM butn
    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        
        selectedWorkoutType = "GYM";
        jButton10.setBackground(new java.awt.Color(234, 69, 76));
        jButton11.setBackground(new java.awt.Color(153, 153, 153));
        
    }//GEN-LAST:event_jButton10ActionPerformed
    //Home butn
    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
            
        selectedWorkoutType = "HOME";
        jButton11.setBackground(new java.awt.Color(234, 69, 76));
        jButton10.setBackground(new java.awt.Color(153, 153, 153));
        
    }//GEN-LAST:event_jButton11ActionPerformed
    //complete butn
    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
        
        int selectedRow = workoutTable.getSelectedRow();

        if (selectedRow == -1) {JOptionPane.showMessageDialog(null, "Select a row!");
        return;
        }

        model.setValueAt("Completed", selectedRow, 3);

        rewriteFile();

        JOptionPane.showMessageDialog(null,"Workout Completed!");
    }//GEN-LAST:event_jButton13ActionPerformed
    
//edit butn
    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        
        int selectedRow = workoutTable.getSelectedRow();

        if (selectedRow == -1) {JOptionPane.showMessageDialog(null, "Select a row first!");
        return;
        }

        String newTitle = JOptionPane.showInputDialog("Enter New Workout Title:");

        if (newTitle == null || newTitle.isEmpty()) {
            return;
        }

        model.setValueAt(newTitle, selectedRow, 0);

        rewriteFile();

        JOptionPane.showMessageDialog(null, "Workout Updated!");
    }//GEN-LAST:event_jButton9ActionPerformed
// add button
    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        parentPanel.removeAll();
        parentPanel.add(plannerPagePanel);
        parentPanel.repaint();
        parentPanel.revalidate();
    }//GEN-LAST:event_jButton8ActionPerformed

//remove butn
    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        int selectedRow = workoutTable.getSelectedRow();

        if (selectedRow == -1) {JOptionPane.showMessageDialog(null, "Select a row first!");
            return;
        }

        model.removeRow(selectedRow);

        rewriteFile();

        JOptionPane.showMessageDialog(null,"Workout Removed!");
    }//GEN-LAST:event_jButton12ActionPerformed
//logout butn
    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        
        int choiceYandN = JOptionPane.showConfirmDialog(null, "Are you sure you want to Logout?" , "Logout" , JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE);
        if (choiceYandN == JOptionPane.YES_OPTION) {
            
            LoginPage lg = new LoginPage();
            lg.setVisible(true);
            this.dispose();
            
            
        }
    }//GEN-LAST:event_jButton4ActionPerformed
    
    public  void clearFields() {
        
        txtWorkoutTitle.setText("");
        txtWorkoutDate.setText("");
        
    }
    
    public  void saveWorkout(String title,String type,String date,String progress){
        
        
         try (FileWriter writer =
                new FileWriter("D:\\Lenovo\\Documents\\JANJAN\\DATABASE\\Database\\" +currentUser + "_User_Data.txt", true)) {

            writer.write(title + "," + type + "," + date + "," + progress + "\n");

        } catch (IOException e) {

            JOptionPane.showMessageDialog(null,"Error Saving File!");
        }
        
    }
    
    private void loadWorkoutData() {

        File file = new File("D:\\Lenovo\\Documents\\JANJAN\\DATABASE\\Database\\" +currentUser + "_User_Data.txt");

        if (!file.exists()) {
            
            return;
        }

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split(",");

                if (data.length == 4) {

                    model.addRow(new Object[]{
                        data[0],
                        data[1],
                        data[2],
                        data[3]
                    });
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,"Error Loading File!");
        }
    }
    
    private void rewriteFile() {

        try (FileWriter writer = new FileWriter("D:\\Lenovo\\Documents\\JANJAN\\DATABASE\\Database\\" + currentUser + "_User_Data.txt")) {

            for (int i = 0; i < model.getRowCount(); i++) {

                writer.write(
                        model.getValueAt(i, 0) + "," +
                        model.getValueAt(i, 1) + "," +
                        model.getValueAt(i, 2) + "," +
                        model.getValueAt(i, 3) + "\n"
                );
            }

        } catch (IOException e) {

            JOptionPane.showMessageDialog(null, "Error Updating File!");
        }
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
    private javax.swing.JPanel accountPagePanel;
    private javax.swing.JPanel habitPagePanel;
    private javax.swing.JPanel homeBG;
    private javax.swing.JPanel homePagePanel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JPanel jPanel33;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel37;
    private javax.swing.JPanel jPanel38;
    private javax.swing.JPanel jPanel39;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel40;
    private javax.swing.JPanel jPanel41;
    private javax.swing.JPanel jPanel42;
    private javax.swing.JPanel jPanel43;
    private javax.swing.JPanel jPanel44;
    private javax.swing.JPanel jPanel45;
    private javax.swing.JPanel jPanel46;
    private javax.swing.JPanel jPanel47;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel parentPanel;
    private javax.swing.JPanel plannerPagePanel;
    private javax.swing.JTextField txtWorkoutDate;
    private javax.swing.JTextField txtWorkoutTitle;
    private javax.swing.JTable workoutTable;
    // End of variables declaration//GEN-END:variables
}
