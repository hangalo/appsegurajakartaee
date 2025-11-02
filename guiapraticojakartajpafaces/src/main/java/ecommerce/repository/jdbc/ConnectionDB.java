/*
 * Decompiled with CFR 0.152.
 */
package ecommerce.repository.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {

    private static final String URL = "jdbc:mysql://127.0.0.1:3306/sample_app?useSSL=false&serverTimezone=UTC";
    private static final String DRIVERMYSQL8 = "com.mysql.cj.jdbc.Driver";
    private static final String USER = "informatica";
    private static final String PASSWORD = "Hangalo%123*";

    public static Connection getConnection() {
        Connection con;
        try {

            Class.forName(DRIVERMYSQL8);
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException ex) {
            System.err.println("Erro na conexao com a base de dados: " + ex.getMessage());
            return null;
        }
        return con;
    }

}
