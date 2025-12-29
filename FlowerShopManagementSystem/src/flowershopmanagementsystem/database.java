/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package flowershopmanagementsystem;

//import java.sql.Connection;
//import java.sql.DriverManager;
//
///**
// *
// * @author MarcoMan
// *
// * Channel: https://www.youtube.com/channel/UCPgcmw0LXToDn49akUEJBkQ
// */
//public class database {
//
//    public static Connection connectDb(){
//
//        try{
//
//            Class.forName("com.mysql.jdbc.Driver");
//
//            Connection connect = DriverManager.getConnection("jdbc:mysql://localhost/flower", "root", ""); // root is the default username : )
//            return connect;
//        }catch(Exception e){e.printStackTrace();}
//        return null;
//    }
//
//}
//
//package cafeshopmanagementsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class database {

    private static final String URL =
            "jdbc:mysql://localhost:3309/cafe?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection connectDb() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
            return null;
        }
    }
}
