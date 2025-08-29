/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainform;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class MainForm {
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
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
