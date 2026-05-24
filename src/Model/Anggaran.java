/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author jakiin
 */
public class Anggaran {
    private int id;
    private String username;
    private String kategori;
    private float batas;

    public Anggaran() {}

    public Anggaran(String username, String kategori, float batas) {
        this.username = username;
        this.kategori = kategori;
        this.batas = batas;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public float getBatas() { return batas; }
    public void setBatas(float batas) { this.batas = batas; }
}