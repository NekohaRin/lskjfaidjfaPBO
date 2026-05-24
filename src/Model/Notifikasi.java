/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author jakiin
 */

public abstract class Notifikasi {

    public enum Level { INFO, WARNING, DANGER }

    protected String username;
    protected float nilaiAktual;

    public Notifikasi(String username, float nilaiAktual) {
        this.username = username;
        this.nilaiAktual = nilaiAktual;
    }

    // ── Abstract methods (POLYMORPHISM) ─────────────────────────
    /** Setiap jenis notifikasi punya pesan berbeda */
    public abstract String getPesan();

    /** Setiap jenis notifikasi punya judul berbeda */
    public abstract String getJudul();

    /** Level urgensi: INFO, WARNING, atau DANGER */
    public abstract Level getLevel();

    /** Apakah kondisi notifikasi ini perlu ditampilkan */
    public abstract boolean perluDitampilkan();

    // ── Concrete methods ─────────────────────────────────────────
    public String getUsername() { return username; }
    public float getNilaiAktual() { return nilaiAktual; }

    /** Format angka ke Rupiah */
    protected String formatRupiah(float nilai) {
        return String.format("Rp %,.0f", nilai);
    }
}