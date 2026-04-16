/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

/**
 *
 * @author abdoulrazak
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {
    
    private static Connection conn;
    private static String url="jdbc:oracle:thin:@//127.0.0.1:1521/GDR1";
    private static String user="abdoul";
    private static String pass="network";
    public static Connection getConnexion()
    {
        if(conn==null){
            
           try
           {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                conn=DriverManager.getConnection(url,user,pass);
           }catch(ClassNotFoundException e)
           {
               e.printStackTrace();
           
           }catch(SQLException e)
           {
               e.printStackTrace();
           }
        }
        return conn;
    }
    
}
