package Admin.Setting;

import Connection_Model.MySQL;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
/**
 *
 * @author SHANGZ
 */
public class Backup_Setting extends javax.swing.JPanel {

    public Backup_Setting() {
        initComponents();
        start();
    }

    private void start() {
        backupPathField.setEditable(false);
        if (manualButton.isSelected()) {
            jLabel2.setEnabled(false);
            dailyRadio.setEnabled(false);
            weeklyRadio.setEnabled(false);
            monthlyRadio.setEnabled(false);
        }
        
        try {
            ResultSet resultSet = MySQL.execute("SELECT * FROM `backup_restore` WHERE `id`='backup'");
            
            backupPathField.setText(resultSet.getString("path"));
            if (resultSet.getString("option").equals(1)) {
                manualButton.setSelected(true);
            }else{
                autoButton.setSelected(true);
                if (resultSet.getString("shedule").equals(1)) {
                    dailyRadio.setSelected(true);
                }else if (resultSet.getString("shedule").equals(2)) {
                    weeklyRadio.setSelected(true);
                }else if (resultSet.getString("shedule").equals(3)) {
                    monthlyRadio.setSelected(true);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BackupScheduleGroup = new javax.swing.ButtonGroup();
        BackupOptionGroup = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        backupPathField = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        dailyRadio = new javax.swing.JRadioButton();
        weeklyRadio = new javax.swing.JRadioButton();
        monthlyRadio = new javax.swing.JRadioButton();
        jLabel3 = new javax.swing.JLabel();
        autoButton = new javax.swing.JRadioButton();
        manualButton = new javax.swing.JRadioButton();
        jButton2 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        jLabel1.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel1.setText("Choose Backup Location : ");

        backupPathField.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N

        jButton1.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(102, 255, 102));
        jButton1.setText("Save");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Choose Backup Schedule :");

        BackupScheduleGroup.add(dailyRadio);
        dailyRadio.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        dailyRadio.setSelected(true);
        dailyRadio.setText("Daily");

        BackupScheduleGroup.add(weeklyRadio);
        weeklyRadio.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        weeklyRadio.setText("7 Days");

        BackupScheduleGroup.add(monthlyRadio);
        monthlyRadio.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        monthlyRadio.setText("30 Days");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Choose Backup Option :");

        BackupOptionGroup.add(autoButton);
        autoButton.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        autoButton.setSelected(true);
        autoButton.setText("Auto Backup");
        autoButton.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                autoButtonItemStateChanged(evt);
            }
        });

        BackupOptionGroup.add(manualButton);
        manualButton.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        manualButton.setText("Manual Backup");
        manualButton.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                manualButtonItemStateChanged(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jButton2.setText("Select");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Poppins", 1, 36)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 102));
        jLabel4.setText("Backup Setting");
        jLabel4.setToolTipText("");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(backupPathField, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton2))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(manualButton)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(autoButton))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(dailyRadio)
                                    .addGap(50, 50, 50)
                                    .addComponent(weeklyRadio)
                                    .addGap(50, 50, 50)
                                    .addComponent(monthlyRadio)))
                            .addComponent(jLabel2)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(116, 116, 116)
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 391, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jLabel4)))
                .addContainerGap(235, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(72, 72, 72)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(backupPathField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2))
                .addGap(98, 98, 98)
                .addComponent(jLabel3)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(autoButton)
                    .addComponent(manualButton))
                .addGap(81, 81, 81)
                .addComponent(jLabel2)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dailyRadio)
                    .addComponent(weeklyRadio)
                    .addComponent(monthlyRadio))
                .addGap(103, 103, 103)
                .addComponent(jButton1)
                .addGap(65, 65, 65))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        JFileChooser jfc = new JFileChooser();
        jfc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        jfc.showOpenDialog(this);

        String date = (new SimpleDateFormat("yyyy-MM-dd").format(new Date()));

        try {
            File selectedFile = jfc.getSelectedFile();
            String filePath = selectedFile.getParent() + File.separator + selectedFile.getName();

            String path = filePath + "\\" + date + ".sql";

            File file = new File(path);
            if (file.createNewFile()) {
                backupPathField.setText(path);
            } else {
                System.out.println("File already exist");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String path = backupPathField.getText();
        int option = 0;
        int schedule = 0;

        try {
            if (path.isBlank()) {
                JOptionPane.showMessageDialog(this, "Select Backup Location","Warning",JOptionPane.WARNING_MESSAGE);
            }else if (manualButton.isSelected()) {
                option = 1;
            }else if (autoButton.isSelected()) {
                option = 2;
                if (dailyRadio.isSelected()) {
                    schedule = 1;
                }else if (weeklyRadio.isSelected()) {
                    schedule = 2;
                }else if (monthlyRadio.isSelected()) {
                    schedule = 3;
                }
            }else{
                MySQL.execute("UPDATE `backup_restore` SET `path`='"+path+"', `option`='"+option+"', `schedule`='"+schedule+"' WHERE `id`='backup'");
                JOptionPane.showMessageDialog(this, "Backup Setting Saved!", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
            }
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void autoButtonItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_autoButtonItemStateChanged
        jLabel2.setEnabled(true);
        dailyRadio.setEnabled(true);
        weeklyRadio.setEnabled(true);
        monthlyRadio.setEnabled(true);
    }//GEN-LAST:event_autoButtonItemStateChanged

    private void manualButtonItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_manualButtonItemStateChanged
        jLabel2.setEnabled(false);
        dailyRadio.setEnabled(false);
        weeklyRadio.setEnabled(false);
        monthlyRadio.setEnabled(false);
    }//GEN-LAST:event_manualButtonItemStateChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup BackupOptionGroup;
    private javax.swing.ButtonGroup BackupScheduleGroup;
    private javax.swing.JRadioButton autoButton;
    private javax.swing.JTextField backupPathField;
    private javax.swing.JRadioButton dailyRadio;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JRadioButton manualButton;
    private javax.swing.JRadioButton monthlyRadio;
    private javax.swing.JRadioButton weeklyRadio;
    // End of variables declaration//GEN-END:variables
}
