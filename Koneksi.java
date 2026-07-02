/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AplikasiObat;

import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi {

    public static Connection getConnection() {
        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

           conn = DriverManager.getConnection(
    "jdbc:mysql://127.0.0.1:3307/db_apotek_ojol",
    "root",
    ""
);

            System.out.println("Koneksi Berhasil");

        } catch (Exception e) {
            System.out.println("Koneksi Gagal: " + e.getMessage());
        }

        return conn;
    }
}