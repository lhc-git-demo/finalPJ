package com.jep.cnp.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Simple JDBC Connection util for H2 file-based DB.
 * Creates tables coupon and product if they don't exist.
 */
public class ConnectionUtil {
    private static final String URL = "jdbc:h2:~/cupon_product_db;MODE=MySQL;AUTO_SERVER=TRUE";
    private static final String USER = "sa";
    private static final String PASS = "";

    static {
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(URL, USER, PASS);
        ensureSchema(conn);
        return conn;
    }

    // Create tables if not exists
    private static void ensureSchema(Connection conn) {
        try (Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS coupon ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "code VARCHAR(255) UNIQUE NOT NULL, "
                    + "discount DECIMAL(10,2) NOT NULL, "
                    + "exp_date VARCHAR(50) )");
            st.execute("CREATE TABLE IF NOT EXISTS product ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "name VARCHAR(255) NOT NULL, "
                    + "description VARCHAR(2000), "
                    + "price DECIMAL(19,2) NOT NULL, "
                    + "coupon_code VARCHAR(255) )");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}