
package com.deepdetect;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;

public class VulnerableSearch {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter media title to search: ");
        String title = scanner.nextLine();

        // Vulnerable SQL query
        String sql = "SELECT * FROM media WHERE title = '"
                     + title + "'";

        try (
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {

            System.out.println("\nSearch Results:");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Type: " + rs.getString("media_type"));

                System.out.println("--------------------");
            }

            if (!found) {
                System.out.println("No records found.");
            }

        } catch (Exception e) {

            System.out.println("Database error occurred.");
            e.printStackTrace();

        }

        scanner.close();
    }
}
