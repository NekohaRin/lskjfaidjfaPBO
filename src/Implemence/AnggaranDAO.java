/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implemence;


import Connector.Connector;
import Model.Anggaran;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.*;

/**
 *
 * @author jakiin
 */
public class AnggaranDAO {

    private Connection getConn() { return Connector.konek(); }

    public void simpan(Anggaran a) {
        String sql = "INSERT INTO anggaran (username, kategori, batas) VALUES (?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE batas = VALUES(batas)";
        try (Connection con = getConn();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, a.getUsername());
            pst.setString(2, a.getKategori());
            pst.setFloat(3, a.getBatas());
            pst.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(AnggaranDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Anggaran> getByUsername(String username) {
        List<Anggaran> list = new ArrayList<>();
        String sql = "SELECT * FROM anggaran WHERE username = ?";
        try (Connection con = getConn();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, username);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Anggaran a = new Anggaran();
                    a.setId(rs.getInt("id"));
                    a.setUsername(rs.getString("username"));
                    a.setKategori(rs.getString("kategori"));
                    a.setBatas(rs.getFloat("batas"));
                    list.add(a);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(AnggaranDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }

    public void hapus(int id) {
        String sql = "DELETE FROM anggaran WHERE id = ?";
        try (Connection con = getConn();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(AnggaranDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}