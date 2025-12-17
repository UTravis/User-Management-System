package com.travis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Controller {
    //CREATE
    public void addUser(User user) {
        String createQuery = "INSERT INTO users (name, email) VALUES (?, ?)";

        try (Connection con = DBConnection.connect(); PreparedStatement pstmt = con.prepareStatement(createQuery)) {

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());

            pstmt.executeUpdate();
            System.out.println("User added successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //READ ALL
    public List<User> getUsers(){
        String readQuery = "SELECT * FROM users";
        
        List<User> users = new ArrayList<>();
        try (Connection con = DBConnection.connect(); Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(readQuery);) {
            
            while (rs.next()) {
                users.add(new User(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email")
                ));
            }
            return users;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    //UPDATE
    public void updateUser(User user){
        String updateQuery = "UPDATE users SET name = ?, email = ? WHERE id = ?";

        try (Connection con = DBConnection.connect(); PreparedStatement pstmt = con.prepareStatement(updateQuery)) {
            
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setInt(3, user.getId());

            pstmt.executeUpdate();
            System.out.println("User updated successfully!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //DELETE
    public void deleteUser(int id){
        String deleteQuery = "DELETE FROM users WHERE id = ?";

        try (Connection con = DBConnection.connect(); PreparedStatement pstmt = con.prepareStatement(deleteQuery)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("User deleted successfully!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}
