package com.cityshop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class PlainDatabase {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:h2:mem:shop";
        try (Connection db = DriverManager.getConnection(url, "sa", "");
             Statement statement = db.createStatement()) {
            statement.execute("""
                    CREATE TABLE product (
                        id INT PRIMARY KEY,
                        name VARCHAR(40),
                        price INT
                    )
                    """);
            String sql = "INSERT INTO product VALUES (?, ?, ?)";
            try (PreparedStatement insert = db.prepareStatement(sql)) {
                insert.setInt(1, 1);
                insert.setString(2, "Lamp");
                insert.setInt(3, 1200);
                insert.executeUpdate();
                insert.setInt(1, 2);
                insert.setString(2, "Chair");
                insert.setInt(3, 3400);
                insert.executeUpdate();
            }
            try (ResultSet rows = statement.executeQuery(
                    "SELECT id, name, price FROM product")) {
                while (rows.next()) {
                    System.out.println(rows.getInt("id") + " "
                            + rows.getString("name") + " "
                            + rows.getInt("price"));
                }
            }
        }
    }
}
