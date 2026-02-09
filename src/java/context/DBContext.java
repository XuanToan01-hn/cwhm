
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package context;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Nhat
 */

public class DBContext {

    protected Connection connection;
// cho ms sql
    public DBContext() {
        try {
            // Edit URL , username, password to authenticate with your MS SQL Server
            String url = "jdbc:sqlserver://localhost:1433;databaseName=swp391_wh";
            String username = "sa";
            String password = "123";
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Kết nối MySQL thành công!");
        } catch (ClassNotFoundException | SQLException ex) {
            System.out.println(ex);
        }
    }
    
//    public DBContext() {
//        try {
//            // 1. MySQL Connection URL
//            // Cấu trúc: jdbc:mysql://hostname:port/databaseName
//            String url = "jdbc:mysql://localhost:3306/swp391_wh";
//            
//            // 2. MySQL credentials (mặc định thường là root)
//            String username = "root"; 
//            String password = "your_password_here";
//
//            // 3. MySQL Driver class (Connector/J)
//            // Lưu ý: "com.mysql.cj.jdbc.Driver" dùng cho MySQL 8.0+
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            connection = DriverManager.getConnection(url, username, password);
//            System.out.println("Kết nối MySQL thành công!");
//            
//        } catch (ClassNotFoundException | SQLException ex) {
//            System.err.println("Lỗi kết nối: " + ex.getMessage());
//        }
//    }
    
    public static void main(String[] args) {
        new DBContext();
    }
    
}
