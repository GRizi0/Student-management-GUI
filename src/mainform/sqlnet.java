/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainform;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class sqlnet {
     Connection con = null;
    
   
 
 public static  Connection connectDB(){
     
     try{
         
         Class.forName("org.sqlite.JDBC");
                 Connection con = DriverManager.getConnection("jdbc:sqlite:records.db");
                 
                 
                 
                 return con;
     }catch(Exception e){
         JOptionPane.showMessageDialog(null, e);
         return null;
    
     }  
     }
}
/*
DefaultTableModel dtm = (DefaultTableModel) jTable1.getModel();
        int selectedRow = jTable1.getSelectedRow();
 if(selectedRow== 1){
     if(dtm.getRowCount()== 0){
         JOptionPane.showMessageDialog(this, "Table is Empty");
     }else{
         JOptionPane.showMessageDialog(this, "Please Single Row Only");
     }
 }else{
     dtm.removeRow(selectedRow);
}
DELETE BTN
 int selectedRow = jTable1.getSelectedRow();
 if(selectedRow== 1){
     if(dtm.getRowCount()== 0){
         JOptionPane.showMessageDialog(this, "Table is Empty");
     }else{
         JOptionPane.showMessageDialog(this, "Please Single Row Only");
     }
 }else{
     dtm.removeRow(selectedRow);
 }

LOGIN

 if (tUser.getText().equals("")){
            JOptionPane.showMessageDialog(this, "Please Fill out Username");
        }
        else if(txtPass.getText().equals("")){
              
            JOptionPane.showMessageDialog(this, "Please Fill out Password");
                                                    
            }
        else if (tUser.getText().equals("Admin")&& txtPass.getText().equals("ADMIN123")){
            JOptionPane.showMessageDialog(this, "Login Successful");
            
        Dashboard GtoDB = new Dashboard();
        
        GtoDB.setVisible(true);
        GtoDB.setLocationRelativeTo(this);
        
        this.dispose();
        }
        else {
            JOptionPane.showMessageDialog(this, "Wrong Username or Password","Message", JOptionPane.ERROR_MESSAGE);
        }
            
       MOUSECLICKED

 int viewRow = jTable1.getSelectedRow();

    if (viewRow != -1) {
        // Get the TableRowSorter from the table
        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) jTable1.getRowSorter();

        // Convert the view row index to the model row index
        int modelRow = sorter.convertRowIndexToModel(viewRow);
        
        
        if(sorter != null){
            modelRow = sorter.convertRowIndexToModel(viewRow);
        }

        // Get the table model
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

     
       
       txtID.setText(model.getValueAt(modelRow, 0).toString());
        txtName.setText(model.getValueAt(modelRow, 1).toString());
         txtGender.setText(model.getValueAt(modelRow, 2).toString());
          txtCourse.setText(model.getValueAt(modelRow, 3).toString());
          
         
        
    }   



 
 */


