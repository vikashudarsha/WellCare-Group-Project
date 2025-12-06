package Admin.Setting;

import Connection_Model.MySQL;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.sql.ResultSet;

/**
 *
 * @author SHANGZ
 */
public class Backup_Restore extends javax.swing.JPanel {

    
    public Backup_Restore() {
        initComponents();
//        start();
//        backupPath();
    }
    
//    private void start(){
//        backupPathField.setEditable(false);
//        restoreFileField.setEditable(false);
//    }
//    
//    private void backupPath(){
//        try {
//            ResultSet resultSet = MySQL.execute("SELECT `path` FROM `backup_restore` WHERE `id`='backup'");
//            if (resultSet.getString("path").equals("")) {
//                backupPathField.setText("");
//            }else{
//                backupPathField.setText(resultSet.getString("path"));
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 804, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 660, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
