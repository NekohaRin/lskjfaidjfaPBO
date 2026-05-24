package Implemence;

import Connector.Connector;
import Model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import Interface.UserImplement;

public class UserDAO implements UserImplement {

    @Override
    public boolean login(User user) {
        boolean valid = false;

        try (Connection con = Connector.konek()) {
            String sql = "SELECT * FROM user WHERE username = ? AND password = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, user.getUsername());
            pst.setString(2, user.getPassword());

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                valid = true;
            }
            rs.close();
            pst.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error saat login: " + e.getMessage());
            e.printStackTrace();
        }

        return valid;
    }

    @Override
    public boolean register(User user) {
        boolean success = false;

        try (Connection con = Connector.konek()) {
            // Cek dulu apakah username sudah ada
            String checkSql = "SELECT * FROM user WHERE username = ?";
            PreparedStatement checkPst = con.prepareStatement(checkSql);
            checkPst.setString(1, user.getUsername());
            ResultSet rs = checkPst.executeQuery();

            if (rs.next()) {
                // Username sudah dipakai
                JOptionPane.showMessageDialog(null, "Username sudah digunakan!");
                success = false;
            } else {
                // Insert user baru
                String insertSql = "INSERT INTO user(username, password) VALUES (?, ?)";
                PreparedStatement insertPst = con.prepareStatement(insertSql);
                insertPst.setString(1, user.getUsername());
                insertPst.setString(2, user.getPassword());

                int rowsInserted = insertPst.executeUpdate();
                success = rowsInserted > 0;

                insertPst.close();
            }

            rs.close();
            checkPst.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error saat registrasi: " + e.getMessage());
            e.printStackTrace();
        }

        return success;
    }

}
