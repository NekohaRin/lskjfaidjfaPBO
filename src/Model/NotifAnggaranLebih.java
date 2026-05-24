/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author jakiin
 */

public class NotifAnggaranLebih extends Notifikasi {

    private float batasAnggaran;
    private String kategori;

    public NotifAnggaranLebih(String username, String kategori,
                               float pengeluaranAktual, float batasAnggaran) {
        super(username, pengeluaranAktual);
        this.kategori = kategori;
        this.batasAnggaran = batasAnggaran;
    }

    @Override
    public String getPesan() {
        float selisih = nilaiAktual - batasAnggaran;
        return String.format(
            "Pengeluaran kategori \"%s\" sudah %s, melebihi anggaran %s sebesar %s.",
            kategori,
            formatRupiah(nilaiAktual),
            formatRupiah(batasAnggaran),
            formatRupiah(selisih)
        );
    }

    @Override
    public String getJudul() {
        return "⚠ Anggaran Terlampaui — " + kategori;
    }

    @Override
    public Level getLevel() {
        return Level.DANGER;
    }

    @Override
    public boolean perluDitampilkan() {
        return nilaiAktual > batasAnggaran;
    }

    public float getBatasAnggaran() { return batasAnggaran; }
    public String getKategori() { return kategori; }
}