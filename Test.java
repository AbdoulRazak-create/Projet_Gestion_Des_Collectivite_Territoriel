/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

/**
 *
 * @author abdoulrazak
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Login log=new Login();
        log.setVisible(true);
        System.out.println("\nBonjour mon cher patient informaticien\n");
        String url="jdbc:oracle:thin:@//127.0.0.1:1521/GDR1";
        String user="abdoul";
        String pass="network";
        String requete="select * from agent";
        String requet="select * from agent where ida=?";
        Connection conn=null;
        
        try
        {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn=DriverManager.getConnection(url,user,pass);
            conn.setAutoCommit(false);
            PreparedStatement pstm=conn.prepareStatement(requet,ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
            pstm.setInt(1,1);
            ResultSet resultset=pstm.executeQuery();
            Statement statement=conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
           /// ResultSet resultset=statement.executeQuery(requete);
            resultset.first();
            //while(resultset.next()){
                System.out.println("\nAvant modification");
                System.out.print("\nNom:"+resultset.getString("nom")+"\tPrenom:"+resultset.getString("prenom"));
            /*}*/
            
           /* resultset.first();
            if(!(resultset.getConcurrency()==ResultSet.CONCUR_READ_ONLY)){
                //resultset.moveToInsertRow();
            resultset.updateString("nom","Fati");
            resultset.updateRow();
            }
            statement.executeUpdate("update agent set nom='Fati' where prenom='Abdoul Razak'");
            resultset=statement.executeQuery(requete);
            resultset.first();
            System.out.println("\nApres modification");*/
                //while(resultset.next())
                // System.out.print("\nNom:"+resultset.getString("nom")+"\tPrenom:"+resultset.getString("prenom"));
            
            System.out.println("\nConnexion a la base de donnee reussie\n");
        }catch(ClassNotFoundException e)
        {
            System.out.print("\nErreur de class\n");
            e.printStackTrace();
        }catch(SQLException e)
        {
            System.out.print("\nErreur de SQL\n");
            e.printStackTrace();
        }
        
    } 

    private static Login Login() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
