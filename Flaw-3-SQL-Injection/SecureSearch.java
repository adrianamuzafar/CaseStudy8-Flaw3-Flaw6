
package com.deepdetect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SecureSearch {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter media title to search: ");
        String title = scanner.nextLine();

        // Secure SQL query using PreparedStatement
        String sql = "SELECT * FROM media WHERE title = ?";
        //? acts as a placeholder.
        //setString() binds the user's input as a value.
        //SQL commands and user input are kept separate.

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)
        ) {

            pstmt.setString(1, title);

            try (ResultSet rs = pstmt.executeQuery()) {

                System.out.println("\nSearch Results:");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Title: " + rs.getString("title"));
                    System.out.println("Type: " + rs.getString("media_type"));
                    System.out.println("----------------");
                }

                if (!found) {
                    System.out.println("No records found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error occurred.");
        }

        scanner.close();
    }
}
