package Koneksi;

import java.sql.*; //memangil plugin sql
import javax.swing.*; //memanggil mysql jdbc

public class koneksi {
    public static Connection koneksiDB() {
        try {
            Class.forName("com.mysql.jdbc.Driver"); //memanggil driver JDBC
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/reservasi_hotel", "root", "");
            return conn;
        } catch (ClassNotFoundException|SQLException e) {
            JOptionPane.showMessageDialog(null, e);
            
            
        }
        return null;
    }
}

