package databse.pckg.myapp;

import java.sql.*;

public class Database {
    
    Connection conn;
    
    public Database(){
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost/empresa", "root", "Admin$1234");
        } catch (ClassNotFoundException | SQLException ex) {
            System.getLogger(Database.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }      
    }   
    
    public ResultSet ExecuteQuery(String sql){      
        try {
            Statement cmd = conn.createStatement();
            return cmd.executeQuery(sql);
        } catch (SQLException ex) {
            System.getLogger(Database.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }       
    }
    
    public void Close(){
        try{
            conn.close();
        } catch (SQLException ex) {
            System.getLogger(Database.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}